package tests;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class TestBase {

    protected static final String BASE_URL = "http://localhost:8080";
    protected static final String AUTH_TOKEN = "perm-YWRtaW50ZXN0.NDEtMQ==.dX4XUGekk6exWntuF1KJNPoWaWFzvO";

    private static RequestSpecification requestSpec;

    public static RequestSpecification getRequestSpec() {
        if (requestSpec == null) {
            requestSpec = RestAssured.given()
                    .baseUri(BASE_URL)
                    .header("Authorization", "Bearer " + AUTH_TOKEN)
                    .header("Accept", "application/json")
                    .header("Content-Type", "application/json");
        }
        return requestSpec;
    }
}
