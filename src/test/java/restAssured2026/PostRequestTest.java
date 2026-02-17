package restAssured2026;

import org.json.JSONObject;
import org.junit.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PostRequestTest {

    @Test
    public void createUserTest() {

        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1/create";

        // Create JSON Request Body
        JSONObject requestBody = new JSONObject();
        requestBody.put("name", "Raghu");
        requestBody.put("salary", "123456");
        requestBody.put("age", "47");

        // Send POST Request
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post();

        // Print Status Code
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        // Print Complete Response
        System.out.println("Complete Response:");
        System.out.println(response.asString());

        // Print Response Body Only
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Print Status Line
        String statusLine = response.getStatusLine();
        System.out.println("Status Line: " + statusLine);

        // Print Content Type
        String contentType = response.getContentType();
        System.out.println("Content Type: " + contentType);

        // Print Response Time
        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime + " ms");
    }
}
