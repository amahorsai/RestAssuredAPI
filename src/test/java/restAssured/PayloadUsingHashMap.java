package restAssured;

import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import static io.restassured.matcher.RestAssuredMatchers.*;

public class PayloadUsingHashMap {
	@Test
	
	public void createPayloadUsingHashMap() {
		
		HashMap payload = new HashMap();
		payload.put("id", "101");
		payload.put("title","Engineer");
		payload.put("body", "ABC");
		payload.put("userId", "101");
		
		given()
		
		   .contentType("appliacation/json")
		   .accept("application/json")
		   .body(payload)
		.when()
		   .post("https://jsonplaceholder.typicode.com/posts")
		.then()
		   .statusCode(200)
		   .body("title",equalTo("Engineer"))
		   .log().all();
		
		    
	}

}
