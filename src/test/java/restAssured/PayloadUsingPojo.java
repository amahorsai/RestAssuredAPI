package restAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import io.restassured.internal.http.Status;
import com.google.gson.Gson;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

public class PayloadUsingPojo {
	@Test
public void createPayloadUsingPOJO() {
	
        PostPojo payload = new PostPojo();
        payload.setId(101);
        payload.setTitle("Architect");
        payload.setBody("XYZ");
        payload.setUserId(234);

		 given()
		 .contentType("appilacation/json")
		 .accept("application/json")
		 .body(payload)
		 .when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		 .then()
		 .statusCode(201)
		 .body("title",equalTo("Architect")) 
		 .log().all();

}
}

