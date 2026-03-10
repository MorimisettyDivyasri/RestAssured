package getCallAutomation;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class GetAutomationUsingStaticImport {
    public static void main(String[] args){
//       Response res =  given().baseUri("https://petstore.swagger.io/v2")
//                .when()
//                .get("/store/inventory")
//                .then().extract().response();
//       System.out.println(res.prettyPrint());

        //2nd way
       Response response =  get("https://petstore.swagger.io/v2/store/inventory");
        System.out.println(response.getStatusCode());
    }
}
