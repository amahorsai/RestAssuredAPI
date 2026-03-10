package restAssured;

import java.util.HashMap;

import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class PostCalls {
	
	@Test
	public void postCalls() {
		
		HashMap payload = new HashMap();
		 payload.put("name", "Abhishek");
		 payload.put("salary", "10000");
		 payload.put("age", "30");
		 
		 given()
		 .contentType("application/json")
		 .accept("application/json")
		 .body(payload);
		 when()
		 .post("https://dummy.restapiexample.com/api/v1/create")
		 .then()
		 .statusCode(200)
		 .body("data.name",equalTo("Abhishek"))	
		 .log().all();
	}

}
