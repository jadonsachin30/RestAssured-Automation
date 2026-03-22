package builders;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory {


    public static RequestSpecification getRequestspec(){
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getBaseUri())
                .addHeader("Content-Type","application/json")
                .build();
    }
}
