package getCallAutomation;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import org.testng.annotations.Test;

public class AutomatingPostmanGetCall {
    @Test
    public void getWorkspaces(){
        given().baseUri("https://petstore.swagger.io/v2")
                .when().get("/store/inventory")
                .then().
                statusCode(200)
                .body("pending",equalTo(15));
//        System.out.println(res.asString());
    }
}
