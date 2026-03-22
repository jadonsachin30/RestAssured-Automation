package Bookings;


import builders.RequestSpecFactory;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import restUtils.RestUtils;
import utils.JsonUtils;
import utils.Utils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class Booking {


    Map<String,String> data = Utils.getJsonDataasmap("booking/bookingApiData.json");
    String endpoint = data.get("uri");
    Map<String,Object> payload = Payloads.getBookingPayloadFromMap();


    public Booking() throws IOException {
    }

    @Test(groups = {"smoke"})
    public void createBooking(){
        Response response = RestUtils.performPost(endpoint, payload, new HashMap<>());
        response.print();
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(groups = {"smoke"})
    public void sampleTest(){
        given()
                .spec(RequestSpecFactory.getRequestspec())
                .when()
                .get("/54")
                .then()
                .log().all()
                .statusCode(200);
        String json = JsonUtils.readJsonFile("src/main/resources/testData/createBooking.json");
        System.out.print(json);
    }
}
