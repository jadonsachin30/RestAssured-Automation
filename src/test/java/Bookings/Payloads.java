package Bookings;

import net.datafaker.Faker;

import java.util.HashMap;
import java.util.Map;

public class Payloads {

    public static String getBookingPayload(String firstName, String lastName, int totalPrice){
        return "{\n" +
                "    \"firstname\" : \" " + firstName + " \",\n" +
                "    \"lastname\" : \"  " + lastName + "   \",\n" +
                "    \"totalprice\" : " + totalPrice + ",\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";
    }

    public static Map<String,Object> getBookingPayloadFromMap(String firstName, String lastName, int totalPrice){
       Map<String,Object> mainPayload = new HashMap<>();
       Map<String,Object> bookingDates = new HashMap<>();
       bookingDates.put("checkin","2020-01-01");
        bookingDates.put("checkout","2020-01-02");
        mainPayload.put("firstname",firstName);
        mainPayload.put("lastname", lastName);
        mainPayload.put("totalprice", totalPrice);
        mainPayload.put("depositpaid", true);
        mainPayload.put("bookingdates",bookingDates);
        mainPayload.put("additionalneeds", "Breakfast");

        return mainPayload;
    }

    public static Map<String,Object> getBookingPayloadFromMap(){
        Map<String,Object> mainPayload = new HashMap<>();
        Map<String,Object> bookingDates = new HashMap<>();
        Faker faker = new Faker();
        bookingDates.put("checkin","2020-01-01");
        bookingDates.put("checkout","2020-01-02");
        mainPayload.put("firstname",faker.name().firstName());
        mainPayload.put("lastname", faker.name().lastName());
        mainPayload.put("totalprice", faker.number().digits(4));
        mainPayload.put("depositpaid", true);
        mainPayload.put("bookingdates",bookingDates);
        mainPayload.put("additionalneeds", "Breakfast");

        return mainPayload;
    }

}
