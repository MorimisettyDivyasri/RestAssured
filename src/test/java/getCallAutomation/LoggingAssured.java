package getCallAutomation;
import io.restassured.config.LogConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class LoggingAssured {
    public static void main(String[] args){
        Response res = given().baseUri("https://petstore.swagger.io/v2")
                .config(config.logConfig(LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails())) //for both request and response
                //.log().all()  //request logs
                .when().get("/store/inventory")
                .then()
                //.log().all() //response logs
                //.log().ifValidationFails()  //display only if error is observed
                .assertThat().statusCode(200)
                .extract().response();
    }
}
