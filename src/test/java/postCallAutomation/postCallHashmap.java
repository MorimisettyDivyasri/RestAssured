package postCallAutomation;

import org.testng.annotations.Test;
import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class postCallHashmap {

    @Test
    public void automatePostCall(){

        HashMap<String,Object> inobj  = new HashMap<>();

        inobj.put("id",2);
        inobj.put("petId",0);
        inobj.put("quantity",0);
        inobj.put("shipDate","2026-03-08T10:36:40.931Z");
        inobj.put("status","placed");
        inobj.put("complete",true);

        given()
                .baseUri("https://petstore.swagger.io/v2")
                .contentType("application/json")
                .body(inobj)

                .when()
                .post("/store/order")

                .then()
                .assertThat()
                .statusCode(200)

                // Field validations
                .body("id", notNullValue())
                .body("petId", equalTo(0))
                .body("quantity", equalTo(0))
                .body("status", equalTo("placed"))
                .body("complete", equalTo(true));
    }
}