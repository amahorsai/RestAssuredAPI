package restAssured;

import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class GetCalls {
	
	@Test
	public void getCall1() {
		given()
		.contentType("application/json")
		.when()
		.get("https://dummy.restapiexample.com/api/v1/employees")
		.then()
		.statusCode(200);
	
	
	}

}
