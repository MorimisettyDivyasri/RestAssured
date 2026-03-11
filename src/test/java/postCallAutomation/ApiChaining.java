package postCallAutomation;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiChaining{

    @Test
    public void apiChainingTest(){

        HashMap<String,Object> inobj = new HashMap<>();

        inobj.put("id",2);
        inobj.put("petId",0);
        inobj.put("quantity",0);
        inobj.put("shipDate","2026-03-08T10:36:40.931Z");
        inobj.put("status","placed");
        inobj.put("complete",true);

        // POST CALL
        Response response = given()
                .baseUri("https://petstore.swagger.io/v2")
                .contentType("application/json")
                .body(inobj)

                .when()
                .post("/store/order")

                .then()
                .statusCode(200)
                .extract().response();

        // Extract ID from response
        int orderId = response.jsonPath().getInt("id");

        System.out.println("Created Order ID: " + orderId);

        // GET CALL using extracted ID
        given()
                .baseUri("https://petstore.swagger.io/v2")

                .when()
                .get("/store/order/" + orderId)

                .then()
                .statusCode(200)
                .body("id", equalTo(orderId));
    }
}
