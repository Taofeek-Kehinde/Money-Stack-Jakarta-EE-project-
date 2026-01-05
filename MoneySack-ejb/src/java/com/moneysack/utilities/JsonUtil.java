package com.moneysack.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import java.text.SimpleDateFormat;
//import java.util.List;
//import java.util.Map;

public class JsonUtil {
    private static final ObjectMapper mapper = new ObjectMapper();
    
    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd"));
    }
    
    public static String toJson(Object object) {
        try {
            return mapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new RuntimeException("Error converting to JSON", e);
        }
    }
    
    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Error parsing JSON", e);
        }
    }
    
    public static JsonObject createResponse(boolean success, String message) {
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("success", success);
        builder.add("message", message);
        return builder.build();
    }
    
    public static JsonObject createResponse(boolean success, String message, Object data) {
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("success", success);
        builder.add("message", message);
        builder.add("data", toJson(data));
        return builder.build();
    }
    
    public static JsonObject createErrorResponse(String message) {
        return createResponse(false, message);
    }
    
    public static JsonObject createSuccessResponse(String message, Object data) {
        return createResponse(true, message, data);
    }
    
    public static JsonObject createSuccessResponse(String message) {
        return createResponse(true, message);
    }
}