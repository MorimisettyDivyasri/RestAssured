package postCallAutomation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostWithDataProvider {

    @DataProvider(name = "orderData")
    public Object[][] getData(){

        return new Object[][]{
                {1,10,2},
                {2,20,5},
                {3,30,1}
        };
    }

    @Test(dataProvider = "orderData")
    public void createOrder(int id, int petId, int quantity){

        HashMap<String,Object> body = new HashMap<>();

        body.put("id", id);
        body.put("petId", petId);
        body.put("quantity", quantity);
        body.put("shipDate","2026-03-08T10:36:40.931Z");
        body.put("status","placed");
        body.put("complete",true);

        given()
                .baseUri("https://petstore.swagger.io/v2")
                .contentType("application/json")
                .body(body)

                .when()
                .post("/store/order")

                .then()
                .statusCode(200)
                .body("id", equalTo(id));
    }
}