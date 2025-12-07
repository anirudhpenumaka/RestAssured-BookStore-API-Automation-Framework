package tests;

import base.BaseTest;
import base.Endpoints;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetBooksTest extends BaseTest {

    @Test
    public void getBooks() {

        given()
        .when()
            .get(Endpoints.GET_BOOKS)
        .then()
            .statusCode(200)
            .body("books.size()", greaterThan(0));
    }
}
