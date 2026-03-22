package utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class JsonUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String readJsonFile(String filePath){
        try{
            FileInputStream fis = new FileInputStream(filePath);
            if(fis == null){
                throw new RuntimeException("Json file not found");
            }

            return new String(fis.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read json file",e);
        }
    }

    public static String convertObjectToJson(Object object){
        try{
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T convertJsonToObject(String json, Class<T> clazz){
        try{
            return  objectMapper.readValue(json,clazz);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
