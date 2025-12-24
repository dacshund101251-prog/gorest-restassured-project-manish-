package testbase;



import com.gorest.constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {

    @BeforeClass
    public static void init() {
        RestAssured.baseURI = "https://gorest.co.in";

        RestAssured.basePath = Path.USERS;
    }
}