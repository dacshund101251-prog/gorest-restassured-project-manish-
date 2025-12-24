package cucumber.steps;



import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import java.util.List;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.withArgs;
import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.Matchers.*;

public class MyStepdefs {

    static ValidatableResponse response;
    static int id;

    static String name;
    static String email;
    static String gender;
    static String status;

    static String endpoint;

    static List<String> titles;
    static List<Integer> userIds;
    static List<String> bodies;
    static int totalPosts;
    static String extractedBody;


    //  Replace with your real token
    static final String TOKEN = "YOUR_GOREST_TOKEN_HERE";

    @Given("the GoRest base URI is set")
    public void theGoRestBaseURIIsSet() {
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
    }

    @And("I have a valid authorization token")
    public void iHaveAValidAuthorizationToken() {
        // Token is applied per request, nothing to execute here
    }

    @When("I send a POST request to create a user with:")
    public void iSendAPOSTRequestToCreateAUserWith(io.cucumber.datatable.DataTable table) {

        var data = table.asMap(String.class, String.class);

        name = data.get("name");
        email = data.get("email");
        gender = data.get("gender");
        status = data.get("status");

        response =
                RestAssured
                        .given()
                        .header("Authorization", "Bearer " + TOKEN)
                        .contentType(ContentType.JSON)
                        .body(data)
                        .when()
                        .post("/users")
                        .then();
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int statusCode) {
        response.statusCode(statusCode);
    }

    @And("the user id should be generated")
    public void theUserIdShouldBeGenerated() {
        id = response.extract().path("id");
        response.body("id", notNullValue());
    }

    @When("I send a GET request for the created user")
    public void iSendAGETRequestForTheCreatedUser() {
        response =
                RestAssured
                        .given()
                        .header("Authorization", "Bearer " + TOKEN)
                        .when()
                        .get("/users/" + id)
                        .then();
    }

    @Then("the response should contain the correct user details")
    public void theResponseShouldContainTheCorrectUserDetails() {
        response
                .body("name", equalTo(name))
                .body("email", equalTo(email))
                .body("gender", equalTo(gender))
                .body("status", equalTo(status));
    }

    @Given("a user already exists")
    public void aUserAlreadyExists() {
        // User already created in previous steps
    }

    @When("I send a PUT request to update the user with:")
    public void iSendAPUTRequestToUpdateTheUserWith(io.cucumber.datatable.DataTable table) {

        var data = table.asMap(String.class, String.class);

        status = data.get("status");

        response =
                RestAssured
                        .given()
                        .header("Authorization", "Bearer " + TOKEN)
                        .contentType(ContentType.JSON)
                        .body(data)
                        .when()
                        .put("/users/" + id)
                        .then();
    }

    @And("the user status should be {string}")
    public void theUserStatusShouldBe(String expectedStatus) {
        response.body("status", equalTo(expectedStatus));
    }

    @When("I send a DELETE request for the user")
    public void iSendADELETERequestForTheUser() {
        response =
                RestAssured
                        .given()
                        .header("Authorization", "Bearer " + TOKEN)
                        .when()
                        .delete("/users/" + id)
                        .then();
    }

    @When("I send a GET request for the deleted user")
    public void iSendAGETRequestForTheDeletedUser() {
        response =
                RestAssured
                        .given()
                        .header("Authorization", "Bearer " + TOKEN)
                        .when()
                        .get("/users/" + id)
                        .then();
    }

    @And("the endpoint {string} is available")
    public void theEndpointIsAvailable(String endpoint) {
        this.endpoint = endpoint;
    }

    @When("I send a GET request with page {int} and per_page {int}")
    public void iSendAGETRequestWithPageAndPer_page(int page, int perPage) {
        response =
                RestAssured
                        .given()
                        .queryParam("page", page)
                        .queryParam("per_page", perPage)
                        .when()
                        .get(endpoint)
                        .then()
                        .statusCode(200);
    }

    @And("the total number of posts should be {int}")
    public void theTotalNumberOfPostsShouldBe(int expectedCount) {
        response.body("size()", equalTo(expectedCount));
    }

    @And("the title of post with id {int} should be")
    public void theTitleOfPostWithIdShouldBe(int postId, String expectedTitle) {
        response
                .body("find { it.id == %s }.title", withArgs(postId), equalTo(expectedTitle));
    }

    @And("the response should contain user_id {int}")
    public void theResponseShouldContainUser_id(int userId) {
        response.body("user_id", hasItem(userId));
    }

    @And("the response should contain user_ids:")
    public void theResponseShouldContainUser_ids(DataTable table) {

        List<Integer> expectedIds =
                table.asList(String.class)
                        .stream()
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

        response.body("user_id", hasItems(expectedIds.toArray()));
    }

    @And("the body of post with user_id {int} should be")
    public void theBodyOfPostWithUser_idShouldBe(int userId, String expectedBody) {
        response
                .body("find { it.user_id == %s }.body", withArgs(userId), equalTo(expectedBody));
    }

    @Then("I extract all post titles")
    public void iExtractAllPostTitles() {
        titles = response.extract().path("title");
    }

    @And("I extract total number of posts")
    public void iExtractTotalNumberOfPosts() {
        totalPosts = response.extract().path("size()");
    }

    @And("I extract the body of the {int}th post")
    public void iExtractTheBodyOfTheThPost(int index) {
        extractedBody = response.extract().path("[" + (index - 1) + "].body");
    }

    @And("I extract user_id of all posts")
    public void iExtractUser_idOfAllPosts() {
        userIds = response.extract().path("user_id");
    }

    @And("I extract titles of all posts")
    public void iExtractTitlesOfAllPosts() {
        titles = response.extract().path("title");
    }

    @And("I extract titles of posts where user_id is {int}")
    public void iExtractTitlesOfPostsWhereUser_idIs(int userId) {
        titles =
                response.extract()
                        .path("findAll { it.user_id == %s }.title", String.valueOf(userId));
    }

    @And("I extract body of post with id {int}")
    public void iExtractBodyOfPostWithId(int postId) {
        extractedBody =
                response.extract()
                        .path("find { it.id == %s }.body", String.valueOf(postId));
    }
}