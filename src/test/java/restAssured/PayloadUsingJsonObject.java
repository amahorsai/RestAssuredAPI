package restAssured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PayloadUsingJsonObject {
	@Test
	public void createPayLoadUsingJsonObject() {
		JsonObject payload = new JsonObject();
		payload.put("id",101);
		payload.put("title","Engineer");
		payload.put("body","ABC");
		payload.put("userId",101);
		
		given()
		    .contentType("application/json")
              .accept("application/json")
              .body(payload);
		when()
		    .post("https://jsonplaceholder.typicode.com/posts")
		    .then()
		    .statusCode(201)
		    .body("id", equalTo("101"))
		    .body("title",equalTo("Engineer"))
		    .header("ContentType", "appication/json;")
		    .log().all();
	}

}
