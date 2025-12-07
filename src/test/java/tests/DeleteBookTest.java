package tests;

import base.BaseTest;
import base.Endpoints;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.given;

public class DeleteBookTest extends BaseTest {

    @Test(dependsOnMethods = "tests.ReplaceBookTest.replaceBook")
    public void deleteBook() {

        String payload = PayloadBuilder.deleteBookPayload(userId, isbnAdded);

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload)
        .when()
            .delete(Endpoints.DELETE_BOOK)
        .then()
            .statusCode(204);
    }
}
