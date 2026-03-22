package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class Utils {
    private static ObjectMapper mapper = new ObjectMapper();


    public static Map<String,String> getJsonDataasmap(String jsonFilePath) throws IOException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/" + jsonFilePath;
        System.out.println("debug" + filePath);
        Map<String, String> data = mapper.readValue(new File(filePath), new TypeReference<>(){});

        return data;
    }
}
