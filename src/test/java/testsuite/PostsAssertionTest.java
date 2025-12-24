package testsuite;


import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.BeforeClass;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class PostsAssertionTest extends testbase.TestBase {
    static ValidatableResponse response;

    @BeforeClass
    public static void init() {
        response = RestAssured.given()
                .when()
                .get("https://gorest.co.in/public/v2/posts?page=1&per_page=25")
                .then()
                .statusCode(200);
    }
    @Test
    public void test001(){
        response.body("$.size()", equalTo(25));
    }

    @Test
    public void verifyStoresAssertions() {
        given()
                .when()
                .get("/stores")
                .then()
                .statusCode(200)
                .body("total", equalTo(1561))
                .body("limit", equalTo(10))
                .body("data.name", hasItem("Inver Grove Heights"))
                .body("data.name", hasItems("Roseville","Burnsville","Maplewood"))
                .body("data[1].services[2].storeservices.storeId", equalTo(6))
                .body("data.find { it.name == 'Roseville' }.services[0].storeservices.createdAt",
                        notNullValue())
                .body("data[3].state", equalTo("MN"))
                .body("data[8].name", equalTo("Rochester"))
                .body("data[5].id", equalTo(11))
                .body("data[6].services[3].storeservices.serviceId", equalTo(4));
    }
}