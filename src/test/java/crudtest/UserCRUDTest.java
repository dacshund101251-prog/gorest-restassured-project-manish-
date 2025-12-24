package crudtest;


import com.gorest.constants.EndPoints;
import com.gorest.model.UserPojo;
import com.gorest.utils.PropertyReader;
import io.cucumber.junit.CucumberSerenityRunner;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import testbase.TestBase;

import static io.restassured.RestAssured.given;

@RunWith(CucumberSerenityRunner.class)

public class UserCRUDTest extends TestBase {

    static int userId;
    static String name = "MANISH TestUser";
    static String email = "MANISH" + System.currentTimeMillis() + "@test.com";

    /* ================= CREATE USER ================= */
    @Test
    public void verifyUserCreatedSuccessfully() {

        UserPojo userPojo = new UserPojo();
        userPojo.setName(name);
        userPojo.setEmail(email);
        userPojo.setGender("male");
        userPojo.setStatus("active");

        Response response =
                given()
                        .header("Authorization", "Bearer " + PropertyReader.getInstance().getProperty("token"))
                        .header("Content-Type", "application/json")
                        .when()
                        .body(userPojo)
                        .post();


        response.then().statusCode(201);

        userId = response.jsonPath().getInt("id");
        Assert.assertNotNull(userId);

        System.out.println("User Created with ID: " + userId);
    }

//    /* ================= GET USER ================= */
    @Test
    public void test001() {

        // CREATE USER
        UserPojo userPojo = new UserPojo();
        userPojo.setName("Test User");
        userPojo.setEmail("test" + System.currentTimeMillis() + "@mail.com");
        userPojo.setGender("male");
        userPojo.setStatus("active");

        Response createResponse = SerenityRest.
                given()
                .header("Authorization", "Bearer " + PropertyReader.getInstance().getProperty("token"))
                .header("Content-Type", "application/json")
                .body(userPojo)
                .when()
                .post();

        createResponse.then().statusCode(201);

        userId = createResponse.jsonPath().getInt("id");

        // GET USER
        Response response =SerenityRest.
                given()
                .header("Authorization", "Bearer " + PropertyReader.getInstance().getProperty("token"))
                .pathParam("user_id", userId)
                .when()
                .get(EndPoints.GET_SINGLE_USER_BY_ID);

        response.then().statusCode(200);

        Assert.assertEquals(response.jsonPath().getString("name"), userPojo.getName());
        Assert.assertEquals(response.jsonPath().getString("email"), userPojo.getEmail());
    }


    /* ================= UPDATE USER ================= */
    @Test
    public void test002() {

        UserPojo userPojo = new UserPojo();
        name = "update" + name;
        userPojo.setName(name);
        userPojo.setEmail("updated_" + email);
        userPojo.setStatus("Inactive");
        userPojo.setGender("male");

       String token = "417d626673523bf322f907f0ccc902c864471d98166bd8baa19f40ec9c7be6f1";
        Response response =SerenityRest.
                given()
                .header("Authorization", "Bearer " + PropertyReader.getInstance().getProperty("token"))
                .header("Content-Type", "application/json")
                .pathParam("user_id", userId)
                .when()
                .body(userPojo)
                .put(EndPoints.UPDATED_USER_BY_ID);
        response.then().statusCode(200);


        Assert.assertEquals(response.path("status"), "inactive");
    }

    /* ================= DELETE USER ================= */
    @Test
    public void test003() {

        Response response =SerenityRest.
                given()
                .header("Authorization", "Bearer " + PropertyReader.getInstance().getProperty("token"))
                .pathParam("user_id", userId)
                .when()
                .delete(EndPoints.DELETE_USER_BY_ID);

        response.then().statusCode(204);
    }
}