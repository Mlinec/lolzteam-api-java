package com.lolzteam.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Auto-generated model from the LOLZTEAM API.
 * DO NOT EDIT — regenerate with codegen.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatboxIndexResponse {

    @JsonProperty("rooms")
    private java.util.List<JsonNode> rooms;

    @JsonProperty("ban")
    private JsonNode ban;

    @JsonProperty("ignore")
    private java.util.List<JsonNode> ignore;

    @JsonProperty("permissions")
    private JsonNode permissions;

    @JsonProperty("commands")
    private java.util.List<String> commands;

    @JsonProperty("roomsOnline")
    private JsonNode roomsOnline;

    @JsonProperty("system_info")
    private SystemInfo systemInfo;

    public ChatboxIndexResponse() {}

    public java.util.List<JsonNode> getRooms() {
        return rooms;
    }

    public void setRooms(java.util.List<JsonNode> rooms) {
        this.rooms = rooms;
    }

    public JsonNode getBan() {
        return ban;
    }

    public void setBan(JsonNode ban) {
        this.ban = ban;
    }

    public java.util.List<JsonNode> getIgnore() {
        return ignore;
    }

    public void setIgnore(java.util.List<JsonNode> ignore) {
        this.ignore = ignore;
    }

    public JsonNode getPermissions() {
        return permissions;
    }

    public void setPermissions(JsonNode permissions) {
        this.permissions = permissions;
    }

    public java.util.List<String> getCommands() {
        return commands;
    }

    public void setCommands(java.util.List<String> commands) {
        this.commands = commands;
    }

    public JsonNode getRoomsOnline() {
        return roomsOnline;
    }

    public void setRoomsOnline(JsonNode roomsOnline) {
        this.roomsOnline = roomsOnline;
    }

    public SystemInfo getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }

    @Override
    public String toString() {
        return "ChatboxIndexResponse{" +
            "rooms=" + rooms +
            ", ban=" + ban +
            ", ignore=" + ignore +
            ", permissions=" + permissions +
            ", commands=" + commands +
            ", roomsOnline=" + roomsOnline +
            ", systemInfo=" + systemInfo +
            "}";
    }
}
