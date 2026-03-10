package getCallAutomation;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
@Test
public class GetAutomation {
    public void getUsers(){
        Response response = RestAssured.get("https://petstore.swagger.io/v2/store/inventory\n");
        System.out.println(response.prettyPrint());
        System.out.println(response.getStatusCode());
    }
}
