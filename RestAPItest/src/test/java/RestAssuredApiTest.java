
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import com.fasterxml.jackson.databind.JsonMappingException;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class RestAssuredApiTest {
	@Test
	public void TestApi() throws JsonMappingException, JsonProcessingException {
		  Response response = RestAssured.given()
	                .baseUri("https://fake-json-api.mock.beeceptor.com/users")
	                .when()
	                .get()
	                .then()
	                .extract()
	                .response();

	        // Parse response as JsonPath
	        JsonPath jsonPath = response.jsonPath();

	        // Extract all names
	        List<String> names = jsonPath.getList("name");
	        System.out.println("Names: " + names);

	        // Extract all emails
	        List<String> emails = jsonPath.getList("email");
	        System.out.println("Emails: " + emails);

	        // Extract first user’s name
	        String firstName = jsonPath.getString("[0].name");
	        System.out.println("First user name: " + firstName);

	        // Extract last user’s email
	        String lastEmail = jsonPath.getString("[9].email"); // since you have 10 records
	        System.out.println("Last user email: " + lastEmail);
		// Print response
		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println("Body: " + response.asPrettyString());

	}
}
