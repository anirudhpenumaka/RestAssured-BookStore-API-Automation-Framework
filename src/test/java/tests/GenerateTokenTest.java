package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import base.BaseTest;
import base.Endpoints;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.PayloadBuilder;

public class GenerateTokenTest extends BaseTest {

    @Test(dependsOnMethods = "tests.CreateUserTest.createUser")
    public void generateToken() {

        String payload = PayloadBuilder.generateTokenPayload(userName, password);

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(payload)
                .when()
                    .post(Endpoints.GENERATE_TOKEN)
                .then()
                    .statusCode(200)
                    .body("status", equalTo("Success"))
                    .extract().response();

        token = response.jsonPath().getString("token");
        System.out.println("Generated token = " + token);
    }
}
