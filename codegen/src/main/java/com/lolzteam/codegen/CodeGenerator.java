package com.lolzteam.codegen;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * OpenAPI → Java code generator for LOLZTEAM API.
 * <p>
 * Usage: java -jar codegen.jar schemas/forum.json schemas/market.json lolzteam-api/src/main/java/com/lolzteam
 */
public class CodeGenerator {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final int MAX_ENUM_VALUES = 50;

    // ── Data classes ──

    static class Param {
        String name;
        String javaName;
        String javaType;
        boolean required;
        String description;
        boolean isVec;
        String format;

        Param(String name, String javaName, String javaType, boolean required,
              String description, boolean isVec, String format) {
            this.name = name;
            this.javaName = javaName;
            this.javaType = javaType;
            this.required = required;
            this.description = description;
            this.isVec = isVec;
            this.format = format;
        }
    }

    static class SchemaField {
        String name;
        String javaName;
        String javaType;
        boolean required;
        String description;
        String jsonPropertyName;

        SchemaField(String name, String javaName, String javaType, boolean required,
                    String description) {
            this.name = name;
            this.javaName = javaName;
            this.javaType = javaType;
            this.required = required;
            this.description = description;
            this.jsonPropertyName = name;
        }
    }

    static class SchemaModel {
        String name;
        String javaClassName;
        List<SchemaField> fields;

        SchemaModel(String name, String javaClassName, List<SchemaField> fields) {
            this.name = name;
            this.javaClassName = javaClassName;
            this.fields = fields;
        }
    }

    static class Endpoint {
        String operationId;
        String method;
        String path;
        String tag;
        String summary;
        List<Param> pathParams;
        List<Param> queryParams;
        List<Param> bodyParams;
        String requestBodyContentType;
        boolean isMultipart;
        boolean isForm;
        boolean hasRequestBody;
        String responseType; // Java class name for the response, or "JsonNode"

        Endpoint() {
            pathParams = new ArrayList<>();
            queryParams = new ArrayList<>();
            bodyParams = new ArrayList<>();
            responseType = "JsonNode";
        }
    }

    // ── JSON helpers ──

    static JsonNode resolveRef(JsonNode root, String ref_) {
        String path = ref_.replaceFirst("^#/", "");
        JsonNode current = root;
        for (String segment : path.split("/")) {
            current = current.get(segment);
            if (current == null) return MAPPER.createObjectNode();
        }
        return current;
    }

    static String sanitizeFieldName(String name) {
        // Handle array-style names like "tag_id[]"
        name = name.replace("[]", "");

        StringBuilder sb = new StringBuilder();
        boolean nextUpper = false;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (c == '_' || c == '-' || c == '.') {
                nextUpper = true;
            } else if (nextUpper) {
                sb.append(Character.toUpperCase(c));
                nextUpper = false;
            } else {
                sb.append(c);
            }
        }
        String result = sb.toString();
        // Java reserved words
        switch (result) {
            case "class": return "clazz";
            case "default": return "defaultVal";
            case "new": return "newVal";
            case "switch": return "switchVal";
            case "import": return "importVal";
            case "package": return "packageVal";
            case "public": return "publicVal";
            case "private": return "privateVal";
            default: return result;
        }
    }

    static String toUpperCamelCase(String s) {
        if (s == null || s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        boolean nextUpper = true;
        for (char c : s.toCharArray()) {
            if (c == '_' || c == '-' || c == '.' || c == ' ') {
                nextUpper = true;
            } else if (nextUpper) {
                sb.append(Character.toUpperCase(c));
                nextUpper = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    static String methodNameFromOpId(String opId) {
        String snaked = opId.replace('.', '_');
        String camel = sanitizeFieldName(snaked);
        // Ensure first char is lowercase (Java convention)
        if (!camel.isEmpty() && Character.isUpperCase(camel.charAt(0))) {
            camel = Character.toLowerCase(camel.charAt(0)) + camel.substring(1);
        }
        return camel;
    }

    /**
     * Escape HTML special characters for safe inclusion in Javadoc comments.
     */
    static String escapeJavadoc(String text) {
        if (text == null) return null;
        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("\n", " ");
    }

    static String jsonTypeToJava(JsonNode schema, JsonNode root) {
        if (schema == null || schema.isNull() || schema.isMissingNode()) return "JsonNode";

        if (schema.has("$ref")) {
            return "JsonNode";
        }

        if (schema.has("allOf") && schema.get("allOf").isArray()) {
            JsonNode first = schema.get("allOf").get(0);
            if (first != null) return jsonTypeToJava(first, root);
        }

        if (schema.has("anyOf") && schema.get("anyOf").isArray()) {
            for (JsonNode item : schema.get("anyOf")) {
                if (item.has("type") && "null".equals(item.get("type").asText())) continue;
                return jsonTypeToJava(item, root);
            }
        }

        // Handle multiple types
        if (schema.has("type") && schema.get("type").isArray()) {
            for (JsonNode t : schema.get("type")) {
                if ("null".equals(t.asText())) continue;
                String type = t.asText();
                return mapSimpleType(type, schema, root);
            }
        }

        String type = schema.has("type") ? schema.get("type").asText() : null;
        if (type == null) return "JsonNode";
        return mapSimpleType(type, schema, root);
    }

    private static String mapSimpleType(String type, JsonNode schema, JsonNode root) {
        switch (type) {
            case "integer": return "Long";
            case "number": return "Double";
            case "boolean": return "Boolean";
            case "string": return "String";
            case "array": {
                JsonNode items = schema.get("items");
                String inner = jsonTypeToJava(items, root);
                return "java.util.List<" + inner + ">";
            }
            case "object": return "JsonNode";
            default: return "JsonNode";
        }
    }

    static boolean isBinaryFormat(JsonNode schema) {
        return schema != null && schema.has("format") && "binary".equals(schema.get("format").asText());
    }

    static JsonNode resolvedSchema(JsonNode schema, JsonNode root) {
        if (schema != null && schema.has("$ref")) {
            return resolveRef(root, schema.get("$ref").asText());
        }
        return schema;
    }

    // ── Extraction ──

    static Set<String> requiredFieldsForSchema(JsonNode schema, JsonNode root) {
        schema = resolvedSchema(schema, root);
        Set<String> required = new TreeSet<>();
        if (schema.has("required") && schema.get("required").isArray()) {
            for (JsonNode r : schema.get("required")) {
                required.add(r.asText());
            }
        }
        for (String key : Arrays.asList("allOf", "oneOf", "anyOf")) {
            if (schema.has(key) && schema.get(key).isArray()) {
                Iterator<JsonNode> it = schema.get(key).iterator();
                if (key.equals("allOf")) {
                    while (it.hasNext()) {
                        required.addAll(requiredFieldsForSchema(it.next(), root));
                    }
                } else {
                    // intersection for oneOf/anyOf
                    if (it.hasNext()) {
                        Set<String> intersection = new TreeSet<>(requiredFieldsForSchema(it.next(), root));
                        while (it.hasNext()) {
                            intersection.retainAll(requiredFieldsForSchema(it.next(), root));
                        }
                        required.addAll(intersection);
                    }
                }
            }
        }
        return required;
    }

    static Map<String, JsonNode> collectObjectProperties(JsonNode schema, JsonNode root) {
        schema = resolvedSchema(schema, root);
        Map<String, JsonNode> props = new LinkedHashMap<>();
        if (schema.has("properties") && schema.get("properties").isObject()) {
            Iterator<Map.Entry<String, JsonNode>> it = schema.get("properties").fields();
            while (it.hasNext()) {
                Map.Entry<String, JsonNode> e = it.next();
                props.putIfAbsent(e.getKey(), e.getValue());
            }
        }
        for (String key : Arrays.asList("allOf", "oneOf", "anyOf")) {
            if (schema.has(key) && schema.get(key).isArray()) {
                for (JsonNode item : schema.get(key)) {
                    props.putAll(collectObjectProperties(item, root));
                }
            }
        }
        return props;
    }

    static List<Param> extractRequestBodyParams(JsonNode details, JsonNode root) {
        List<Param> params = new ArrayList<>();
        JsonNode rb = details.get("requestBody");
        if (rb == null) return params;

        JsonNode content = rb.get("content");
        if (content == null || !content.isObject()) return params;

        JsonNode ctSchema = null;
        for (String ct : Arrays.asList("application/json", "multipart/form-data",
                "application/x-www-form-urlencoded")) {
            if (content.has(ct)) {
                ctSchema = content.get(ct);
                break;
            }
        }
        if (ctSchema == null) {
            Iterator<JsonNode> it = content.elements();
            if (it.hasNext()) ctSchema = it.next();
            else return params;
        }

        JsonNode schema = ctSchema.get("schema");
        if (schema == null) return params;

        schema = resolvedSchema(schema, root);
        Set<String> requiredSet = requiredFieldsForSchema(schema, root);
        Map<String, JsonNode> props = collectObjectProperties(schema, root);

        if (!props.isEmpty()) {
            for (Map.Entry<String, JsonNode> entry : props.entrySet()) {
                String pname = entry.getKey();
                JsonNode pschema = entry.getValue();
                boolean required = requiredSet.contains(pname);
                String javaType = jsonTypeToJava(pschema, root);
                String description = pschema.has("description") ? pschema.get("description").asText() : null;
                boolean isVec = javaType.startsWith("java.util.List<");
                String format = pschema.has("format") ? pschema.get("format").asText() : null;

                params.add(new Param(pname, sanitizeFieldName(pname), javaType,
                        required, description, isVec, format));
            }
        }
        return params;
    }

    static String getRequestBodyContentType(JsonNode details) {
        JsonNode rb = details.get("requestBody");
        if (rb == null) return null;
        JsonNode content = rb.get("content");
        if (content == null) return null;
        if (content.has("multipart/form-data")) return "multipart/form-data";
        if (content.has("application/x-www-form-urlencoded")) return "application/x-www-form-urlencoded";
        if (content.has("application/json")) return "application/json";
        Iterator<String> it = content.fieldNames();
        return it.hasNext() ? it.next() : null;
    }

    static List<Endpoint> extractEndpoints(JsonNode root) {
        List<Endpoint> endpoints = new ArrayList<>();
        JsonNode paths = root.get("paths");
        if (paths == null) return endpoints;

        Iterator<Map.Entry<String, JsonNode>> pathIt = paths.fields();
        while (pathIt.hasNext()) {
            Map.Entry<String, JsonNode> pathEntry = pathIt.next();
            String path = pathEntry.getKey();
            JsonNode methods = pathEntry.getValue();

            Iterator<Map.Entry<String, JsonNode>> methodIt = methods.fields();
            while (methodIt.hasNext()) {
                Map.Entry<String, JsonNode> methodEntry = methodIt.next();
                String method = methodEntry.getKey();
                if (!Arrays.asList("get", "post", "put", "delete", "patch").contains(method)) continue;
                JsonNode details = methodEntry.getValue();

                if (!details.has("operationId")) continue;
                String opId = details.get("operationId").asText();

                Endpoint ep = new Endpoint();
                ep.operationId = opId;
                ep.method = method.toUpperCase();
                ep.path = path;
                ep.tag = "Other";
                if (details.has("tags") && details.get("tags").isArray() && details.get("tags").size() > 0) {
                    ep.tag = details.get("tags").get(0).asText();
                }
                ep.summary = details.has("summary") ? details.get("summary").asText() : null;

                // Parse parameters
                if (details.has("parameters") && details.get("parameters").isArray()) {
                    for (JsonNode param : details.get("parameters")) {
                        JsonNode resolved = param;
                        if (param.has("$ref")) {
                            resolved = resolveRef(root, param.get("$ref").asText());
                        }
                        String pname = resolved.has("name") ? resolved.get("name").asText() : null;
                        if (pname == null) continue;

                        String location = resolved.has("in") ? resolved.get("in").asText() : "query";
                        boolean required = "path".equals(location) ||
                                (resolved.has("required") && resolved.get("required").asBoolean(false));

                        JsonNode schema = resolved.get("schema");
                        String javaType = jsonTypeToJava(schema, root);
                        if (!required && !javaType.startsWith("java.util.List<")) {
                            // optional params stay as-is, we'll handle null checks
                        }
                        String description = resolved.has("description") ? resolved.get("description").asText() : null;
                        boolean isVec = javaType.startsWith("java.util.List<");
                        String format = schema != null && schema.has("format") ? schema.get("format").asText() : null;

                        Param p = new Param(pname, sanitizeFieldName(pname.replace("[]", "")),
                                javaType, required, description, isVec, format);

                        if ("path".equals(location)) {
                            ep.pathParams.add(p);
                        } else {
                            ep.queryParams.add(p);
                        }
                    }
                }

                // Request body
                ep.requestBodyContentType = getRequestBodyContentType(details);
                ep.isMultipart = "multipart/form-data".equals(ep.requestBodyContentType);
                ep.isForm = ep.isMultipart || "application/x-www-form-urlencoded".equals(ep.requestBodyContentType);
                ep.hasRequestBody = ep.requestBodyContentType != null &&
                        (method.equals("post") || method.equals("put") || method.equals("patch"));
                ep.bodyParams = extractRequestBodyParams(details, root);

                endpoints.add(ep);
            }
        }
        endpoints.sort(Comparator.comparing(e -> e.operationId));
        return endpoints;
    }

    // ── Code generation ──

    static String generateApiClass(List<Endpoint> endpoints, String prefix, String className) {
        StringBuilder sb = new StringBuilder();
        String pkg = "com.lolzteam." + prefix.toLowerCase();
        sb.append("package ").append(pkg).append(";\n\n");
        sb.append("import com.fasterxml.jackson.databind.JsonNode;\n");
        sb.append("import com.lolzteam.ApiClient;\n");
        sb.append("import com.lolzteam.LolzteamException;\n");
        sb.append("import okhttp3.*;\n\n");
        sb.append("import java.util.ArrayList;\n");
        sb.append("import java.util.List;\n\n");
        sb.append("/**\n");
        sb.append(" * Auto-generated ").append(prefix).append(" API methods.\n");
        sb.append(" * DO NOT EDIT — regenerate with codegen.\n");
        sb.append(" */\n");
        sb.append("public class ").append(className).append(" {\n");
        sb.append("    private final ApiClient client;\n\n");
        sb.append("    public ").append(className).append("(ApiClient client) {\n");
        sb.append("        this.client = client;\n");
        sb.append("    }\n\n");
        sb.append("    public ApiClient getClient() {\n");
        sb.append("        return client;\n");
        sb.append("    }\n");

        // Group by tag
        Map<String, List<Endpoint>> byTag = new LinkedHashMap<>();
        for (Endpoint ep : endpoints) {
            byTag.computeIfAbsent(ep.tag, k -> new ArrayList<>()).add(ep);
        }

        for (Map.Entry<String, List<Endpoint>> entry : byTag.entrySet()) {
            sb.append("\n    // ── ").append(entry.getKey()).append(" ──\n");
            for (Endpoint ep : entry.getValue()) {
                generateMethod(sb, ep, prefix);
            }
        }

        sb.append("}\n");
        return sb.toString();
    }

    static void generateMethod(StringBuilder sb, Endpoint ep, String prefix) {
        String fnName = methodNameFromOpId(ep.operationId);

        boolean isSearch = "Category Search".equals(ep.tag) || "Searching".equals(ep.tag);

        // Javadoc
        sb.append("\n");
        if (ep.summary != null) {
            sb.append("    /**\n");
            sb.append("     * ").append(escapeJavadoc(ep.summary)).append("\n");
            sb.append("     * <p>{@code ").append(ep.method).append(" ").append(ep.path).append("}</p>\n");
            // Document parameters
            for (Param p : ep.pathParams) {
                sb.append("     * @param ").append(p.javaName);
                if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
                sb.append("\n");
            }
            for (Param p : ep.queryParams) {
                if (!p.required) continue;
                sb.append("     * @param ").append(p.javaName);
                if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
                sb.append("\n");
            }
            for (Param p : ep.bodyParams) {
                if (!p.required) continue;
                sb.append("     * @param ").append(p.javaName);
                if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
                sb.append("\n");
            }
            sb.append("     * @return API response as JsonNode\n");
            sb.append("     * @throws LolzteamException on API errors\n");
            sb.append("     */\n");
        }

        // Collect all params for method signature
        List<Param> allParams = new ArrayList<>();
        allParams.addAll(ep.pathParams);

        // Add required params first, then optional
        List<Param> reqParams = new ArrayList<>();
        List<Param> optParams = new ArrayList<>();
        for (Param p : ep.queryParams) {
            if (p.required) reqParams.add(p);
            else optParams.add(p);
        }
        for (Param p : ep.bodyParams) {
            if (p.required) reqParams.add(p);
            else optParams.add(p);
        }

        // Determine if we need a params map approach (many optional params)
        boolean useParamsMap = optParams.size() > 3;

        // Method signature
        sb.append("    public JsonNode ").append(fnName).append("(");

        List<String> sigParams = new ArrayList<>();
        for (Param p : ep.pathParams) {
            sigParams.add(paramType(p) + " " + p.javaName);
        }
        for (Param p : reqParams) {
            sigParams.add(paramType(p) + " " + p.javaName);
        }
        if (useParamsMap) {
            sigParams.add("java.util.Map<String, Object> params");
        } else {
            for (Param p : optParams) {
                sigParams.add(paramType(p) + " " + p.javaName);
            }
        }

        sb.append(String.join(", ", sigParams));
        sb.append(") throws LolzteamException {\n");

        // Build query params
        if (!ep.queryParams.isEmpty()) {
            sb.append("        List<String[]> query = new ArrayList<>();\n");
            for (Param p : ep.queryParams) {
                String accessor;
                if (useParamsMap && !p.required) {
                    accessor = "params != null ? params.get(\"" + p.name.replace("[]", "") + "\") : null";
                    if (p.isVec) {
                        sb.append("        {\n");
                        sb.append("            Object _v = ").append(accessor).append(";\n");
                        sb.append("            if (_v instanceof java.util.List) {\n");
                        sb.append("                for (Object item : (java.util.List<?>) _v) {\n");
                        sb.append("                    query.add(new String[]{\"").append(p.name).append("\", String.valueOf(item)});\n");
                        sb.append("                }\n");
                        sb.append("            }\n");
                        sb.append("        }\n");
                    } else {
                        sb.append("        {\n");
                        sb.append("            Object _v = ").append(accessor).append(";\n");
                        sb.append("            if (_v != null) query.add(new String[]{\"").append(p.name).append("\", String.valueOf(_v)});\n");
                        sb.append("        }\n");
                    }
                } else {
                    accessor = p.javaName;
                    if (p.required) {
                        if (p.isVec) {
                            sb.append("        if (").append(accessor).append(" != null) {\n");
                            sb.append("            for (Object item : ").append(accessor).append(") {\n");
                            sb.append("                query.add(new String[]{\"").append(p.name).append("\", String.valueOf(item)});\n");
                            sb.append("            }\n");
                            sb.append("        }\n");
                        } else {
                            sb.append("        query.add(new String[]{\"").append(p.name).append("\", String.valueOf(").append(accessor).append(")});\n");
                        }
                    } else {
                        if (p.isVec) {
                            sb.append("        if (").append(accessor).append(" != null) {\n");
                            sb.append("            for (Object item : ").append(accessor).append(") {\n");
                            sb.append("                query.add(new String[]{\"").append(p.name).append("\", String.valueOf(item)});\n");
                            sb.append("            }\n");
                            sb.append("        }\n");
                        } else {
                            sb.append("        if (").append(accessor).append(" != null) query.add(new String[]{\"").append(p.name).append("\", String.valueOf(").append(accessor).append(")});\n");
                        }
                    }
                }
            }
        }

        // Build URL path
        String urlExpr;
        if (!ep.pathParams.isEmpty()) {
            String fmt = ep.path;
            for (Param p : ep.pathParams) {
                fmt = fmt.replace("{" + p.name + "}", "\" + " + p.javaName + " + \"");
            }
            urlExpr = "\"" + fmt + "\"";
            // Clean up empty string concat
            urlExpr = urlExpr.replace("\"\" + ", "").replace(" + \"\"", "");
        } else {
            urlExpr = "\"" + ep.path + "\"";
        }

        // Build request body
        if (ep.hasRequestBody && !ep.bodyParams.isEmpty()) {
            if (ep.isMultipart) {
                sb.append("        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder().setType(MultipartBody.FORM);\n");
                for (Param p : ep.bodyParams) {
                    String accessor;
                    if (useParamsMap && !p.required) {
                        accessor = "params != null ? params.get(\"" + p.name + "\") : null";
                    } else {
                        accessor = p.javaName;
                    }
                    if (p.required) {
                        if (p.isVec) {
                            sb.append("        if (").append(accessor).append(" != null) {\n");
                            sb.append("            for (Object item : ").append(accessor).append(") {\n");
                            sb.append("                bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(item));\n");
                            sb.append("            }\n");
                            sb.append("        }\n");
                        } else {
                            sb.append("        bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(").append(accessor).append("));\n");
                        }
                    } else {
                        if (useParamsMap) {
                            sb.append("        {\n");
                            sb.append("            Object _v = ").append(accessor).append(";\n");
                            if (p.isVec) {
                                sb.append("            if (_v instanceof java.util.List) {\n");
                                sb.append("                for (Object item : (java.util.List<?>) _v) {\n");
                                sb.append("                    bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(item));\n");
                                sb.append("                }\n");
                                sb.append("            }\n");
                            } else {
                                sb.append("            if (_v != null) bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(_v));\n");
                            }
                            sb.append("        }\n");
                        } else {
                            if (p.isVec) {
                                sb.append("        if (").append(accessor).append(" != null) {\n");
                                sb.append("            for (Object item : ").append(accessor).append(") {\n");
                                sb.append("                bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(item));\n");
                                sb.append("            }\n");
                                sb.append("        }\n");
                            } else {
                                sb.append("        if (").append(accessor).append(" != null) bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(").append(accessor).append("));\n");
                            }
                        }
                    }
                }
                sb.append("        RequestBody body = bodyBuilder.build();\n");
            } else if (ep.isForm) {
                sb.append("        FormBody.Builder bodyBuilder = new FormBody.Builder();\n");
                for (Param p : ep.bodyParams) {
                    String accessor;
                    if (useParamsMap && !p.required) {
                        accessor = "params != null ? params.get(\"" + p.name + "\") : null";
                    } else {
                        accessor = p.javaName;
                    }
                    if (p.required) {
                        sb.append("        bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(").append(accessor).append("));\n");
                    } else {
                        if (useParamsMap) {
                            sb.append("        { Object _v = ").append(accessor).append("; if (_v != null) bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(_v)); }\n");
                        } else {
                            sb.append("        if (").append(accessor).append(" != null) bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(").append(accessor).append("));\n");
                        }
                    }
                }
                sb.append("        RequestBody body = bodyBuilder.build();\n");
            } else {
                // JSON body
                sb.append("        com.fasterxml.jackson.databind.node.ObjectNode bodyNode = ApiClient.getMapper().createObjectNode();\n");
                for (Param p : ep.bodyParams) {
                    String accessor;
                    if (useParamsMap && !p.required) {
                        accessor = "params != null ? params.get(\"" + p.name + "\") : null";
                    } else {
                        accessor = p.javaName;
                    }
                    if (p.required) {
                        sb.append("        bodyNode.set(\"").append(p.name).append("\", ApiClient.getMapper().valueToTree(").append(accessor).append("));\n");
                    } else {
                        if (useParamsMap) {
                            sb.append("        { Object _v = ").append(accessor).append("; if (_v != null) bodyNode.set(\"").append(p.name).append("\", ApiClient.getMapper().valueToTree(_v)); }\n");
                        } else {
                            sb.append("        if (").append(accessor).append(" != null) bodyNode.set(\"").append(p.name).append("\", ApiClient.getMapper().valueToTree(").append(accessor).append("));\n");
                        }
                    }
                }
                sb.append("        RequestBody body = RequestBody.create(bodyNode.toString(), MediaType.parse(\"application/json\"));\n");
            }
        }

        // Call client
        String requestMethod = isSearch ? "requestSearch" : "request";
        sb.append("        return client.").append(requestMethod).append("(\n");
        sb.append("            \"").append(ep.method.toLowerCase()).append("\",\n");
        sb.append("            ").append(urlExpr).append(",\n");

        if (!ep.queryParams.isEmpty()) {
            sb.append("            query,\n");
        } else {
            sb.append("            null,\n");
        }

        if (ep.hasRequestBody && !ep.bodyParams.isEmpty()) {
            sb.append("            body,\n");
        } else {
            sb.append("            null,\n");
        }

        sb.append("            JsonNode.class);\n");
        sb.append("    }\n");
    }

    static String paramType(Param p) {
        switch (p.javaType) {
            case "Long": return "Long";
            case "Double": return "Double";
            case "Boolean": return "Boolean";
            case "String": return "String";
            default:
                if (p.javaType.startsWith("java.util.List<")) return p.javaType;
                return "Object";
        }
    }

    // ── Main ──

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("Usage: CodeGenerator <forum.json> <market.json> <output_dir>");
            System.exit(1);
        }

        String forumPath = args[0];
        String marketPath = args[1];
        String outputDir = args[2];

        JsonNode forum = MAPPER.readTree(new File(forumPath));
        JsonNode market = MAPPER.readTree(new File(marketPath));

        List<Endpoint> forumEndpoints = extractEndpoints(forum);
        List<Endpoint> marketEndpoints = extractEndpoints(market);

        // Generate ForumApi.java
        String forumCode = generateApiClass(forumEndpoints, "forum", "ForumApi");
        Path forumDir = Paths.get(outputDir, "forum");
        Files.createDirectories(forumDir);
        Files.writeString(forumDir.resolve("ForumApi.java"), forumCode);
        System.err.println("  ✓ ForumApi.java (" + forumEndpoints.size() + " endpoints)");

        // Generate MarketApi.java
        String marketCode = generateApiClass(marketEndpoints, "market", "MarketApi");
        Path marketDir = Paths.get(outputDir, "market");
        Files.createDirectories(marketDir);
        Files.writeString(marketDir.resolve("MarketApi.java"), marketCode);
        System.err.println("  ✓ MarketApi.java (" + marketEndpoints.size() + " endpoints)");

        System.err.println("\n✅ Java code generation complete!");
    }
}
