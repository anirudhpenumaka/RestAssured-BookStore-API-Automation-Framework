package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    // Common for all tests
    protected static final String BASE_URL = "https://demoqa.com";

    // Shared runtime data
    protected static String userName = "anirudhBookUser";
    protected static String password = "Qwerty@12345!";
    protected static String userId;
    protected static String token;
    protected static String isbnAdded;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }
}
