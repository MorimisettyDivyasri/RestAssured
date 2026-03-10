package getCallAutomation;

import io.restassured.http.Header;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class headersUsingRest {

    @Test
    public void getWorkspaces() {
        given()
                .baseUri("https://petstore.swagger.io/v2")
                .when()
                .get("/store/inventory")
                .then()
                .statusCode(200)
                .time(Matchers.lessThan(5000L));
    }
}