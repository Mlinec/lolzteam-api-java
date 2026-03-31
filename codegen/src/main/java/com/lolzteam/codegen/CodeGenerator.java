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
        // Handle names starting with a digit (e.g. "2fa" → "_2fa")
        if (!result.isEmpty() && Character.isDigit(result.charAt(0))) {
            result = "_" + result;
        }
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

    // ── Type mapping for models ──

    /**
     * Map a parameter's javaType to a method-signature type.
     * Lists stay as-is; binary → File; everything else → boxed type.
     */
    static String paramType(Param p) {
        if (p.javaType.startsWith("java.util.List<")) return p.javaType;
        if ("binary".equals(p.format)) return "java.io.File";
        return p.javaType;
    }

    /**
     * Map an OpenAPI schema to a Java model type name, resolving $ref to known model classes.
     */
    static String jsonTypeToJavaModel(JsonNode schema, JsonNode root, Set<String> knownModels, boolean nullable) {
        if (schema == null || schema.isNull() || schema.isMissingNode()) return "JsonNode";

        if (schema.has("$ref")) {
            String ref = schema.get("$ref").asText();
            String typeName = ref.contains("/") ? ref.substring(ref.lastIndexOf('/') + 1) : ref;
            String sanitized = sanitizeModelName(typeName);
            if (knownModels.contains(sanitized)) {
                return sanitized;
            }
            // Resolve and check properties
            JsonNode resolved = resolveRef(root, ref);
            Map<String, JsonNode> props = collectObjectProperties(resolved, root);
            if (!props.isEmpty()) {
                return sanitized;
            }
            return "JsonNode";
        }

        if (schema.has("allOf") && schema.get("allOf").isArray()) {
            JsonNode first = schema.get("allOf").get(0);
            if (first != null) return jsonTypeToJavaModel(first, root, knownModels, nullable);
        }

        if (schema.has("anyOf") && schema.get("anyOf").isArray()) {
            for (JsonNode item : schema.get("anyOf")) {
                if (item.has("type") && "null".equals(item.get("type").asText())) continue;
                return jsonTypeToJavaModel(item, root, knownModels, nullable);
            }
        }

        if (schema.has("type") && schema.get("type").isArray()) {
            for (JsonNode t : schema.get("type")) {
                if ("null".equals(t.asText())) continue;
                return mapSimpleTypeModel(t.asText(), schema, root, knownModels);
            }
        }

        String type = schema.has("type") ? schema.get("type").asText() : null;
        if (type == null) return "JsonNode";
        return mapSimpleTypeModel(type, schema, root, knownModels);
    }

    private static String mapSimpleTypeModel(String type, JsonNode schema, JsonNode root, Set<String> knownModels) {
        switch (type) {
            case "integer": return "Long";
            case "number": return "Double";
            case "boolean": return "Boolean";
            case "string": return "String";
            case "array": {
                JsonNode items = schema.get("items");
                String inner = jsonTypeToJavaModel(items, root, knownModels, false);
                return "java.util.List<" + inner + ">";
            }
            case "object": return "JsonNode";
            default: return "JsonNode";
        }
    }

    /**
     * Clean up a schema name for use as a Java class name.
     * "Resp_UserModel" → "User", "Resp_SystemInfo" → "SystemInfo"
     */
    static String sanitizeModelName(String name) {
        String cleaned = name.replace("Resp_", "").replace("Model", "");
        return toUpperCamelCase(cleaned);
    }

    /**
     * Generate a response type name from an operationId.
     * "Users.Get" → "UsersGetResponse"
     */
    static String responseTypeFromOpId(String opId) {
        String base = toUpperCamelCase(opId.replace('.', '_'));
        return base + "Response";
    }

    /**
     * Extract the 200-response JSON schema from an endpoint's details node.
     * Looks at responses.200.content.application/json.schema (or 201, or first 2xx).
     */
    static JsonNode getResponseSchema(JsonNode details) {
        JsonNode responses = details.get("responses");
        if (responses == null || !responses.isObject()) return null;

        JsonNode resp = responses.get("200");
        if (resp == null) resp = responses.get("201");
        if (resp == null) {
            // Find first 2xx
            Iterator<Map.Entry<String, JsonNode>> it = responses.fields();
            while (it.hasNext()) {
                Map.Entry<String, JsonNode> e = it.next();
                if (e.getKey().startsWith("2")) {
                    resp = e.getValue();
                    break;
                }
            }
        }
        if (resp == null) return null;

        JsonNode content = resp.get("content");
        if (content == null) return null;
        JsonNode json = content.get("application/json");
        if (json == null) return null;
        return json.get("schema");
    }

    /**
     * Get response schema, resolving $ref against root if needed.
     * Returns null if no suitable schema found.
     */
    static JsonNode getResponseSchemaFromRoot(JsonNode details, JsonNode root) {
        JsonNode schema = getResponseSchema(details);
        if (schema == null) return null;
        return resolvedSchema(schema, root);
    }

    // ── Model extraction ──

    /**
     * Extract component schemas (from components/schemas) as SchemaModel objects.
     */
    static List<SchemaModel> extractComponentSchemas(JsonNode root, Set<String> knownModels) {
        List<SchemaModel> models = new ArrayList<>();
        JsonNode schemas = root.path("components").path("schemas");
        if (!schemas.isObject()) return models;

        Iterator<Map.Entry<String, JsonNode>> it = schemas.fields();
        while (it.hasNext()) {
            Map.Entry<String, JsonNode> entry = it.next();
            String name = entry.getKey();
            JsonNode schema = entry.getValue();

            String javaName = sanitizeModelName(name);
            Map<String, JsonNode> props = collectObjectProperties(schema, root);
            if (props.isEmpty()) continue;

            Set<String> required = requiredFieldsForSchema(schema, root);
            List<SchemaField> fields = new ArrayList<>();

            for (Map.Entry<String, JsonNode> prop : props.entrySet()) {
                String fieldName = prop.getKey();
                JsonNode fieldSchema = prop.getValue();
                boolean isRequired = required.contains(fieldName);

                String javaType = jsonTypeToJavaModel(fieldSchema, root, knownModels, !isRequired);
                String desc = fieldSchema.has("description") ? fieldSchema.get("description").asText() : null;

                fields.add(new SchemaField(fieldName, sanitizeFieldName(fieldName), javaType, isRequired, desc));
            }

            models.add(new SchemaModel(name, javaName, fields));
        }
        return models;
    }

    /**
     * Extract response models from inline 200-response schemas in all endpoints.
     */
    static List<SchemaModel> extractResponseModels(JsonNode root, Set<String> knownModels) {
        List<SchemaModel> models = new ArrayList<>();
        JsonNode paths = root.get("paths");
        if (paths == null) return models;

        Iterator<Map.Entry<String, JsonNode>> pathIt = paths.fields();
        while (pathIt.hasNext()) {
            Map.Entry<String, JsonNode> pathEntry = pathIt.next();
            JsonNode methods = pathEntry.getValue();

            Iterator<Map.Entry<String, JsonNode>> methodIt = methods.fields();
            while (methodIt.hasNext()) {
                Map.Entry<String, JsonNode> methodEntry = methodIt.next();
                String method = methodEntry.getKey();
                if (!Arrays.asList("get", "post", "put", "delete", "patch").contains(method)) continue;
                JsonNode details = methodEntry.getValue();

                if (!details.has("operationId")) continue;
                String opId = details.get("operationId").asText();

                JsonNode schema = getResponseSchema(details);
                if (schema == null) continue;

                // Skip $ref responses — they are handled by component schemas
                if (schema.has("$ref")) continue;

                // Resolve through allOf/anyOf if needed
                JsonNode resolved = resolvedSchema(schema, root);
                Map<String, JsonNode> props = collectObjectProperties(resolved, root);
                if (props.isEmpty()) continue;

                String className = responseTypeFromOpId(opId);
                Set<String> required = requiredFieldsForSchema(resolved, root);
                List<SchemaField> fields = new ArrayList<>();

                for (Map.Entry<String, JsonNode> prop : props.entrySet()) {
                    String fieldName = prop.getKey();
                    JsonNode fieldSchema = prop.getValue();
                    boolean isRequired = required.contains(fieldName);

                    String javaType = jsonTypeToJavaModel(fieldSchema, root, knownModels, !isRequired);
                    String desc = fieldSchema.has("description") ? fieldSchema.get("description").asText() : null;

                    fields.add(new SchemaField(fieldName, sanitizeFieldName(fieldName), javaType, isRequired, desc));
                }

                models.add(new SchemaModel(opId, className, fields));
            }
        }
        return models;
    }

    /**
     * Determine the response type for an endpoint.
     */
    static String resolveResponseType(JsonNode details, JsonNode root, Set<String> knownModels) {
        if (!details.has("operationId")) return "JsonNode";
        String opId = details.get("operationId").asText();

        JsonNode schema = getResponseSchema(details);
        if (schema == null) return "JsonNode";

        // $ref → component type
        if (schema.has("$ref")) {
            String ref = schema.get("$ref").asText();
            String typeName = ref.contains("/") ? ref.substring(ref.lastIndexOf('/') + 1) : ref;
            String sanitized = sanitizeModelName(typeName);
            if (knownModels.contains(sanitized)) return sanitized;
            return "JsonNode";
        }

        // Inline object → generated response model
        String candidate = responseTypeFromOpId(opId);
        if (knownModels.contains(candidate)) return candidate;

        // Fallback
        return "JsonNode";
    }

    /**
     * Overloaded endpoint extraction that also resolves response types.
     */
    static List<Endpoint> extractEndpoints(JsonNode root, Set<String> allModelNames) {
        List<Endpoint> endpoints = extractEndpoints(root);
        // Resolve response types for each endpoint
        JsonNode paths = root.get("paths");
        if (paths == null) return endpoints;

        // Build a map of operationId -> details for quick lookup
        Map<String, JsonNode> detailsMap = new LinkedHashMap<>();
        Iterator<Map.Entry<String, JsonNode>> pathIt = paths.fields();
        while (pathIt.hasNext()) {
            Map.Entry<String, JsonNode> pathEntry = pathIt.next();
            JsonNode methods = pathEntry.getValue();
            Iterator<Map.Entry<String, JsonNode>> methodIt = methods.fields();
            while (methodIt.hasNext()) {
                Map.Entry<String, JsonNode> methodEntry = methodIt.next();
                JsonNode details = methodEntry.getValue();
                if (details.has("operationId")) {
                    detailsMap.put(details.get("operationId").asText(), details);
                }
            }
        }

        for (Endpoint ep : endpoints) {
            JsonNode details = detailsMap.get(ep.operationId);
            if (details != null) {
                ep.responseType = resolveResponseType(details, root, allModelNames);
            }
        }

        return endpoints;
    }

    // ── Code generation ──

    /**
     * Generate a Java POJO model class with Jackson annotations.
     */
    static String generateModelClass(SchemaModel model, String pkg) {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(pkg).append(";\n\n");
        sb.append("import com.fasterxml.jackson.annotation.JsonIgnoreProperties;\n");
        sb.append("import com.fasterxml.jackson.annotation.JsonProperty;\n");
        sb.append("import com.fasterxml.jackson.databind.JsonNode;\n\n");

        sb.append("/**\n");
        sb.append(" * Auto-generated model from the LOLZTEAM API.\n");
        sb.append(" * DO NOT EDIT — regenerate with codegen.\n");
        sb.append(" */\n");
        sb.append("@JsonIgnoreProperties(ignoreUnknown = true)\n");
        sb.append("public class ").append(model.javaClassName).append(" {\n\n");

        // Fields
        for (SchemaField field : model.fields) {
            if (field.description != null) {
                sb.append("    /** ").append(escapeJavadoc(field.description)).append(" */\n");
            }
            sb.append("    @JsonProperty(\"").append(field.jsonPropertyName).append("\")\n");
            sb.append("    private ").append(field.javaType).append(" ").append(field.javaName).append(";\n\n");
        }

        // Default constructor
        sb.append("    public ").append(model.javaClassName).append("() {}\n\n");

        // Getters and setters
        for (SchemaField field : model.fields) {
            String capitalized = Character.toUpperCase(field.javaName.charAt(0)) + field.javaName.substring(1);

            // Getter
            sb.append("    public ").append(field.javaType).append(" get").append(capitalized).append("() {\n");
            sb.append("        return ").append(field.javaName).append(";\n");
            sb.append("    }\n\n");

            // Setter
            sb.append("    public void set").append(capitalized).append("(").append(field.javaType).append(" ").append(field.javaName).append(") {\n");
            sb.append("        this.").append(field.javaName).append(" = ").append(field.javaName).append(";\n");
            sb.append("    }\n\n");
        }

        // toString
        sb.append("    @Override\n");
        sb.append("    public String toString() {\n");
        sb.append("        return \"").append(model.javaClassName).append("{\" +\n");
        for (int i = 0; i < model.fields.size(); i++) {
            SchemaField f = model.fields.get(i);
            sb.append("            \"");
            if (i > 0) sb.append(", ");
            sb.append(f.javaName).append("=\" + ").append(f.javaName);
            if (i < model.fields.size() - 1) {
                sb.append(" +\n");
            } else {
                sb.append(" +\n");
            }
        }
        sb.append("            \"}\";\n");
        sb.append("    }\n");

        sb.append("}\n");
        return sb.toString();
    }

    /**
     * Generate a full API class (ForumApi / MarketApi) with typed response methods.
     */
    static String generateApiClass(List<Endpoint> endpoints, String prefix, String className, Set<String> allModelNames) {
        StringBuilder sb = new StringBuilder();
        sb.append("package com.lolzteam.").append(prefix).append(";\n\n");

        // Collect all model imports needed
        Set<String> modelImports = new TreeSet<>();
        for (Endpoint ep : endpoints) {
            if (!"JsonNode".equals(ep.responseType)) {
                modelImports.add(ep.responseType);
            }
        }

        sb.append("import com.fasterxml.jackson.databind.JsonNode;\n");
        sb.append("import com.lolzteam.ApiClient;\n");
        sb.append("import com.lolzteam.LolzteamException;\n");
        if (!modelImports.isEmpty()) {
            sb.append("import com.lolzteam.models.*;\n");
        }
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
                generateMethod(sb, ep, prefix, allModelNames);
            }
        }

        sb.append("}\n");
        return sb.toString();
    }

    /**
     * Generate a single API method within the API class.
     */
    static void generateMethod(StringBuilder sb, Endpoint ep, String prefix, Set<String> allModelNames) {
        String methodName = methodNameFromOpId(ep.operationId);
        String returnType = ep.responseType != null ? ep.responseType : "JsonNode";
        boolean isSearch = "Category Search".equals(ep.tag) || "Searching".equals(ep.tag);

        // Javadoc
        sb.append("\n    /**\n");
        if (ep.summary != null) {
            sb.append("     * ").append(escapeJavadoc(ep.summary)).append("\n");
        }
        sb.append("     * <p>{@code ").append(ep.method).append(" ").append(ep.path).append("}</p>\n");

        // Document params
        for (Param p : ep.pathParams) {
            sb.append("     * @param ").append(p.javaName);
            if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
            sb.append("\n");
        }
        List<Param> requiredParams = new ArrayList<>();
        List<Param> optionalParams = new ArrayList<>();
        for (Param p : ep.queryParams) {
            if (p.required) requiredParams.add(p); else optionalParams.add(p);
        }
        for (Param p : ep.bodyParams) {
            if (p.required) requiredParams.add(p); else optionalParams.add(p);
        }
        for (Param p : requiredParams) {
            sb.append("     * @param ").append(p.javaName);
            if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
            sb.append("\n");
        }
        for (Param p : optionalParams) {
            sb.append("     * @param ").append(p.javaName);
            if (p.description != null) sb.append(" ").append(escapeJavadoc(p.description));
            sb.append(" (optional)");
            sb.append("\n");
        }

        sb.append("     * @return API response as ").append(returnType).append("\n");
        sb.append("     * @throws LolzteamException on API errors\n");
        sb.append("     */\n");

        // Signature
        sb.append("    public ").append(returnType).append(" ").append(methodName).append("(");
        List<String> sigParts = new ArrayList<>();
        for (Param p : ep.pathParams) {
            sigParts.add(paramType(p) + " " + p.javaName);
        }
        for (Param p : requiredParams) {
            sigParts.add(paramType(p) + " " + p.javaName);
        }
        for (Param p : optionalParams) {
            sigParts.add(paramType(p) + " " + p.javaName);
        }
        sb.append(String.join(", ", sigParts));
        sb.append(") throws LolzteamException {\n");

        // Build URL
        String urlExpr;
        if (!ep.pathParams.isEmpty()) {
            StringBuilder urlSb = new StringBuilder("\"");
            String[] segments = ep.path.split("\\{");
            for (int i = 0; i < segments.length; i++) {
                if (i == 0) {
                    urlSb.append(segments[i]);
                } else {
                    int closeBrace = segments[i].indexOf('}');
                    String paramName = segments[i].substring(0, closeBrace);
                    String javaParamName = sanitizeFieldName(paramName);
                    urlSb.append("\" + ").append(javaParamName).append(" + \"");
                    urlSb.append(segments[i].substring(closeBrace + 1));
                }
            }
            urlSb.append("\"");
            urlExpr = urlSb.toString();
        } else {
            urlExpr = "\"" + ep.path + "\"";
        }

        // Query params
        boolean hasQuery = !ep.queryParams.isEmpty();
        if (hasQuery) {
            sb.append("        List<String[]> query = new ArrayList<>();\n");
            for (Param p : ep.queryParams) {
                if (p.required) {
                    if (p.isVec) {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            for (Object item : ").append(p.javaName).append(") {\n");
                        sb.append("                query.add(new String[]{\"").append(p.name).append("\", String.valueOf(item)});\n");
                        sb.append("            }\n");
                        sb.append("        }\n");
                    } else {
                        sb.append("        query.add(new String[]{\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append(")});\n");
                    }
                } else {
                    if (p.isVec) {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            for (Object item : ").append(p.javaName).append(") {\n");
                        sb.append("                query.add(new String[]{\"").append(p.name).append("\", String.valueOf(item)});\n");
                        sb.append("            }\n");
                        sb.append("        }\n");
                    } else {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            query.add(new String[]{\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append(")});\n");
                        sb.append("        }\n");
                    }
                }
            }
        }

        // Body
        boolean hasBody = ep.hasRequestBody && !ep.bodyParams.isEmpty();
        if (hasBody) {
            if (ep.isMultipart) {
                sb.append("        MultipartBody.Builder bodyBuilder = new MultipartBody.Builder()\n");
                sb.append("            .setType(MultipartBody.FORM);\n");
                for (Param p : ep.bodyParams) {
                    if ("binary".equals(p.format)) {
                        if (p.required) {
                            sb.append("        if (").append(p.javaName).append(" != null) {\n");
                            sb.append("            bodyBuilder.addFormDataPart(\"").append(p.name)
                              .append("\", ").append(p.javaName).append(".getName(), RequestBody.create(")
                              .append(p.javaName).append(", MediaType.parse(\"application/octet-stream\")));\n");
                            sb.append("        }\n");
                        } else {
                            sb.append("        if (").append(p.javaName).append(" != null) {\n");
                            sb.append("            bodyBuilder.addFormDataPart(\"").append(p.name)
                              .append("\", ").append(p.javaName).append(".getName(), RequestBody.create(")
                              .append(p.javaName).append(", MediaType.parse(\"application/octet-stream\")));\n");
                            sb.append("        }\n");
                        }
                    } else if (p.isVec) {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            for (Object item : ").append(p.javaName).append(") {\n");
                        sb.append("                bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(item));\n");
                        sb.append("            }\n");
                        sb.append("        }\n");
                    } else if (p.required) {
                        sb.append("        bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append("));\n");
                    } else {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            bodyBuilder.addFormDataPart(\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append("));\n");
                        sb.append("        }\n");
                    }
                }
                sb.append("        RequestBody body = bodyBuilder.build();\n");
            } else if (ep.isForm) {
                sb.append("        FormBody.Builder bodyBuilder = new FormBody.Builder();\n");
                for (Param p : ep.bodyParams) {
                    if (p.isVec) {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            for (Object item : ").append(p.javaName).append(") {\n");
                        sb.append("                bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(item));\n");
                        sb.append("            }\n");
                        sb.append("        }\n");
                    } else if (p.required) {
                        sb.append("        bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append("));\n");
                    } else {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            bodyBuilder.add(\"").append(p.name).append("\", String.valueOf(").append(p.javaName).append("));\n");
                        sb.append("        }\n");
                    }
                }
                sb.append("        RequestBody body = bodyBuilder.build();\n");
            } else {
                // JSON body using ObjectMapper
                sb.append("        java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();\n");
                for (Param p : ep.bodyParams) {
                    if (p.required) {
                        sb.append("        bodyMap.put(\"").append(p.name).append("\", ").append(p.javaName).append(");\n");
                    } else {
                        sb.append("        if (").append(p.javaName).append(" != null) {\n");
                        sb.append("            bodyMap.put(\"").append(p.name).append("\", ").append(p.javaName).append(");\n");
                        sb.append("        }\n");
                    }
                }
                sb.append("        String jsonBody;\n");
                sb.append("        try { jsonBody = com.lolzteam.ApiClient.getMapper().writeValueAsString(bodyMap); }\n");
                sb.append("        catch (com.fasterxml.jackson.core.JsonProcessingException e) { throw new LolzteamException(\"JSON serialization error\", e); }\n");
                sb.append("        RequestBody body = RequestBody.create(jsonBody, MediaType.parse(\"application/json\"));\n");
            }
        }

        // Request call
        String requestFn = isSearch ? "requestSearch" : "request";
        sb.append("        return client.").append(requestFn).append("(\n");
        sb.append("            \"").append(ep.method.toLowerCase()).append("\",\n");
        sb.append("            ").append(urlExpr).append(",\n");
        sb.append("            ").append(hasQuery ? "query" : "null").append(",\n");
        sb.append("            ").append(hasBody ? "body" : "null").append(",\n");
        sb.append("            ").append(returnType).append(".class);\n");
        sb.append("    }\n");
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

        // ── Phase 1: Collect all model names (two-pass) ──

        // First pass: gather component schema names
        Set<String> allModelNames = new TreeSet<>();
        for (JsonNode root : Arrays.asList(forum, market)) {
            JsonNode schemas = root.path("components").path("schemas");
            if (schemas.isObject()) {
                Iterator<String> it = schemas.fieldNames();
                while (it.hasNext()) {
                    String schemaName = it.next();
                    JsonNode schema = schemas.get(schemaName);
                    Map<String, JsonNode> props = collectObjectProperties(schema, root);
                    if (!props.isEmpty()) {
                        allModelNames.add(sanitizeModelName(schemaName));
                    }
                }
            }
        }

        // Second pass: gather response model names
        for (JsonNode root : Arrays.asList(forum, market)) {
            JsonNode paths = root.get("paths");
            if (paths == null) continue;
            Iterator<Map.Entry<String, JsonNode>> pathIt = paths.fields();
            while (pathIt.hasNext()) {
                Map.Entry<String, JsonNode> pathEntry = pathIt.next();
                JsonNode methods = pathEntry.getValue();
                Iterator<Map.Entry<String, JsonNode>> methodIt = methods.fields();
                while (methodIt.hasNext()) {
                    Map.Entry<String, JsonNode> methodEntry = methodIt.next();
                    String method = methodEntry.getKey();
                    if (!Arrays.asList("get", "post", "put", "delete", "patch").contains(method)) continue;
                    JsonNode details = methodEntry.getValue();
                    if (!details.has("operationId")) continue;
                    String opId = details.get("operationId").asText();
                    JsonNode schema = getResponseSchemaFromRoot(details, root);
                    if (schema == null) continue;
                    Map<String, JsonNode> props = collectObjectProperties(schema, root);
                    if (!props.isEmpty()) {
                        allModelNames.add(responseTypeFromOpId(opId));
                    }
                }
            }
        }

        System.err.println("Found " + allModelNames.size() + " model names total");

        // ── Phase 2: Extract models ──

        // Deduplicate: use a map to handle models shared between forum and market
        Map<String, SchemaModel> componentModelsMap = new LinkedHashMap<>();
        for (JsonNode root : Arrays.asList(forum, market)) {
            List<SchemaModel> schemas = extractComponentSchemas(root, allModelNames);
            for (SchemaModel m : schemas) {
                componentModelsMap.putIfAbsent(m.javaClassName, m);
            }
        }
        List<SchemaModel> componentModels = new ArrayList<>(componentModelsMap.values());

        Map<String, SchemaModel> responseModelsMap = new LinkedHashMap<>();
        for (JsonNode root : Arrays.asList(forum, market)) {
            List<SchemaModel> responses = extractResponseModels(root, allModelNames);
            for (SchemaModel m : responses) {
                responseModelsMap.putIfAbsent(m.javaClassName, m);
            }
        }
        List<SchemaModel> responseModels = new ArrayList<>(responseModelsMap.values());

        // ── Phase 3: Generate model files ──

        Path modelsDir = Paths.get(outputDir, "models");
        Files.createDirectories(modelsDir);

        int modelCount = 0;
        for (SchemaModel model : componentModels) {
            String code = generateModelClass(model, "com.lolzteam.models");
            Files.writeString(modelsDir.resolve(model.javaClassName + ".java"), code);
            modelCount++;
        }
        System.err.println("  ✓ " + modelCount + " component models");

        int responseCount = 0;
        for (SchemaModel model : responseModels) {
            String code = generateModelClass(model, "com.lolzteam.models");
            Files.writeString(modelsDir.resolve(model.javaClassName + ".java"), code);
            responseCount++;
        }
        System.err.println("  ✓ " + responseCount + " response models");

        // ── Phase 4: Generate API classes with typed responses ──

        List<Endpoint> forumEndpoints = extractEndpoints(forum, allModelNames);
        List<Endpoint> marketEndpoints = extractEndpoints(market, allModelNames);

        String forumCode = generateApiClass(forumEndpoints, "forum", "ForumApi", allModelNames);
        Path forumDir = Paths.get(outputDir, "forum");
        Files.createDirectories(forumDir);
        Files.writeString(forumDir.resolve("ForumApi.java"), forumCode);

        int forumTyped = (int) forumEndpoints.stream().filter(e -> !"JsonNode".equals(e.responseType)).count();
        System.err.println("  ✓ ForumApi.java (" + forumEndpoints.size() + " endpoints, " + forumTyped + " typed)");

        String marketCode = generateApiClass(marketEndpoints, "market", "MarketApi", allModelNames);
        Path marketDir = Paths.get(outputDir, "market");
        Files.createDirectories(marketDir);
        Files.writeString(marketDir.resolve("MarketApi.java"), marketCode);

        int marketTyped = (int) marketEndpoints.stream().filter(e -> !"JsonNode".equals(e.responseType)).count();
        System.err.println("  ✓ MarketApi.java (" + marketEndpoints.size() + " endpoints, " + marketTyped + " typed)");

        System.err.println("\n✅ Java code generation complete!");
        System.err.println("   Models: " + (modelCount + responseCount) + " (" + modelCount + " component + " + responseCount + " response)");
        System.err.println("   Typed endpoints: " + (forumTyped + marketTyped) + "/" + (forumEndpoints.size() + marketEndpoints.size()));
    }
}
