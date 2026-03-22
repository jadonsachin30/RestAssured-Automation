package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static String path = "src/main/resources/config/";
    private static Properties props = new Properties();

    static {
        try {
            String env = System.getProperty("env","qa");
            FileInputStream fis = new FileInputStream(path + env + ".properties");
            props.load(fis);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load the Config File");
        }

    }

    public static String getBaseUri(){
        String uri= props.getProperty("uri");
        if(uri == null){
            throw new RuntimeException("uri is null");
        }
        else{
            return uri;
        }
    }

    public static int getTimeout(){
        int timeout = Integer.parseInt(props.getProperty("timeout"));
        if(timeout == 0){
            throw new RuntimeException("timeout is not provided");
        }
        else{
            return timeout;
        }
    }


}
