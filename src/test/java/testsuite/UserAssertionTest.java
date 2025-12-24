package testsuite;


import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.BeforeClass;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserAssertionTest extends testbase.TestBase {
    static ValidatableResponse response;

    @BeforeClass
    public static void init() {
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/users?page=1&per_page=20")
                .then()
                .statusCode(200);
    }

    @Test
    public void verifyUserAssertions() {

        given()
                .queryParam("page", 1)
                .queryParam("per_page", 20)
                .when()
                .get("/users")
                .then()
                .statusCode(200)

                // 1. Verify total records
                .body("size()", equalTo(20))

                // 2. Verify at least one name is present
                .body("name", not(empty()))

                // 3. Single name exists
                .body("name", hasItem(any(String.class)))

                // 4. Gender field exists
                .body("gender", everyItem(anyOf(equalTo("male"), equalTo("female"))))

                // 5. Email field not null
                .body("email", everyItem(notNullValue()))

                // 6. Status field exists
                .body("status", everyItem(anyOf(equalTo("active"), equalTo("inactive"))));
    }
}