package Sample;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_NON_BDD_Put {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public void PUT_Request(){

        String token = "087beb67892cd05";
        String bookingId = "3555";


        String payload = "{\n" +
                "    \"firstname\": \"James\",\n" +
                "    \"lastname\": \"Brown\",\n" +
                "    \"totalprice\": 111,\n" +
                "    \"depositpaid\": true,\n" +
                "    \"bookingdates\": {\n" +
                "        \"checkin\": \"2018-01-01\",\n" +
                "        \"checkout\": \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\": \"Breakfast\"\n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" + bookingId);
        r.contentType(ContentType.JSON);
        r.body(payload);
        r.cookie("Token", token);
        r.auth().preemptive().basic("admin", "password123");

        response = r.when().log().all().put();

        vr = response.then().log().all();
        vr.statusCode(200);
    }
}
