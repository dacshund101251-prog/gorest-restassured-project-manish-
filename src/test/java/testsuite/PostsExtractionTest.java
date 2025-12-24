package testsuite;


import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.List;


public class PostsExtractionTest {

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

    public void test001() {

        int totalRecords = response.extract().path("$.size()");
        System.out.println("TOTAL NUMBER OF RECORDS " + totalRecords);
    }

    @Test
    public void test002() {

        String fifteenthBody = response.extract().path("[14].body");
        System.out.println("[14].body");
    }

    @Test
    public void test003() {

        List<Integer> userIds = response.extract().path("user_id");
        System.out.println("user_id");
    }

    @Test
    public void test004() {

        List<String> titles = response.extract().path("title");
        System.out.println("All Titles: " + titles);
    }

}