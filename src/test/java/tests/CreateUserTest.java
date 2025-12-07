package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import base.BaseTest;
import base.Endpoints;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.PayloadBuilder;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUser() {

        String payload = PayloadBuilder.createUserPayload(userName, password);

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(payload)
                .when()
                    .post(Endpoints.CREATE_USER)
                .then()
                    .statusCode(201)
                    .body("username", equalTo(userName))
                    .extract().response();

        userId = response.jsonPath().getString("userID");
        System.out.println("Created userId = " + userId);
    }
}
