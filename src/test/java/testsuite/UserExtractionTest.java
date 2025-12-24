package testsuite;


import testbase.TestBase;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.List;

import static io.restassured.RestAssured.given;



public class UserExtractionTest extends TestBase {

    @Test
    public void extractUserData() {
        Response response = given()
                .queryParam("page", 1)
                .queryParam("per_page", 20)
                .when()
                .get("/users")
                .then().statusCode(200).extract().response();

        List<Integer> ids = response.jsonPath().getList("id");
        List<String> names = response.jsonPath().getList("name");

        System.out.println("All IDs: " + ids);
        System.out.println("All Names: " + names);
        System.out.println("5th Name: " + names.get(4));
        System.out.println("Inactive Names: " + response.jsonPath().getList("findAll { it.status == 'inactive' }.name"));
        System.out.println("Genders of Active Users: " + response.jsonPath().getList("findAll { it.status == 'active' }.gender"));
        System.out.println("Female Names: " + response.jsonPath().getList("findAll { it.gender == 'female' }.name"));
        System.out.println("Emails of Inactive Users: " + response.jsonPath().getList("findAll { it.status == 'inactive' }.email"));
        System.out.println("IDs of Male Users: " + response.jsonPath().getList("findAll { it.gender == 'male' }.id"));
        System.out.println("All Statuses: " + response.jsonPath().getList("status"));
        System.out.println("Email of Lal Dwivedi: " + response.jsonPath().getString("find { it.name == 'Lal Dwivedi' }.email"));
        System.out.println("Gender of ID 5914189: " + response.jsonPath().getString("find { it.id == 5914189 }.gender"));
    }
}