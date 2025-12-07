package tests;

import base.BaseTest;
import base.Endpoints;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReplaceBookTest extends BaseTest {

    @Test(dependsOnMethods = "tests.AddBookTest.addBookToUser")
    public void replaceBook() {

        // get another ISBN for replacement
        String newIsbn =
                given()
                    .get(Endpoints.GET_BOOKS)
                    .jsonPath()
                    .getString("books[1].isbn");

        String payload = PayloadBuilder.replaceBookPayload(userId, newIsbn);

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload)
            .pathParam("ISBN", isbnAdded)
        .when()
            .put(Endpoints.REPLACE_BOOK)
        .then()
            .statusCode(200)
            .body("books[0].isbn", equalTo(newIsbn));

        isbnAdded = newIsbn; // update for delete step
    }
}
