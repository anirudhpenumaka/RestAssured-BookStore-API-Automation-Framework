package tests;

import base.BaseTest;
import base.Endpoints;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AddBookTest extends BaseTest {

    @Test(dependsOnMethods = "tests.GenerateTokenTest.generateToken")
    public void addBookToUser() {

        // Get first ISBN from book list
        String isbn =
                given()
                    .get(Endpoints.GET_BOOKS)
                    .jsonPath()
                    .getString("books[0].isbn");

        String payload = PayloadBuilder.addBookPayload(userId, isbn);

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload)
        .when()
            .post(Endpoints.ADD_BOOKS)
        .then()
            .statusCode(201)
            .body("books[0].isbn", equalTo(isbn));

        isbnAdded = isbn;
        System.out.println("Added ISBN = " + isbnAdded);
    }
}
