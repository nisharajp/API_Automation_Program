package Sample;

import io.restassured.RestAssured;

public class MultipleTestCase {

    public static void main(String[] args){

        String pincode = "110048";
        RestAssured
                .given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pincode)

                .when()
                .get()

                .then()
                .log().all().statusCode(200);

        pincode = "@";

        RestAssured
                .given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pincode)

                .when()
                .get()

                .then()
                .log().all().statusCode(200);

        pincode = " ";

        RestAssured
                .given()
                .baseUri("https://api.postalpincode.in")
                .basePath("/pincode/" + pincode)

                .when()
                .get()

                .then()
                .log().all().statusCode(200);
    }
}
