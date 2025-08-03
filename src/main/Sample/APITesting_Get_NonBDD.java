package Sample;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;



public class APITesting_Get_NonBDD {

    RequestSpecification r;
    Response response;
    ValidatableResponse vs;

    @Test
    public void Get_non_bdd(){
        String pincode = "110001";

        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/" + pincode);

        response = r.when().log().all().get();
        System.out.println(response.asString());

        vs = response.then().log().all();
        vs.statusCode(200);

    }
}
