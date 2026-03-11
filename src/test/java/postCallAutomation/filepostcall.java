package postCallAutomation;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class filepostcall {
    private static String readJSONfile(String filepath){
        try {
            return new String(Files.readAllBytes(Paths.get(filepath)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    public void automatePostCallReadingFromFile(){
        String jsonPayloadpath = readJSONfile("src/main/resources/jsonfiles/Create.json");
        String workspaceName = RandomStringUtils.randomNumeric(10);
        String workSpacePayload = jsonPayloadpath.replace("{{number}}",workspaceName);
        System.out.println(workspaceName);
        given().baseUri("https://petstore.swagger.io/v2")
                .contentType("application/json")
                .body(workSpacePayload)
                .when().post("/store/order")
                .then().assertThat().statusCode(200);
    }

}
