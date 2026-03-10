package restAssured;

import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.HashMap;

import static io.restassured.matcher.RestAssuredMatchers.*;

public class PayloadUsingjsonFile {
	
	@Test
	public void createPayloadUsingJsonFile() {
		
		File payload = new File("C:\\Users\\dell\\eclipse-workspace\\RestPractice\\src\\test\\resources\\payload.json");
		
		given()
		 .contentType("appilacation/json")
		 .accept("application/json")
		 .body(payload)
		 .when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		 .then()
		 .statusCode(201)
		 .body("title",equalTo("Anuj")) 
		 .log().all();
		 

	}

}
