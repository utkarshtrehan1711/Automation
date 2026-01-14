package test;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import org.testng.Assert;
import static org.hamcrest.Matchers.*;

public class TestExample {
	@Test
	public void test1() {
		
		Response response=get("https://api.restful-api.dev/objects");
		int status=response.getStatusCode();
		
		System.out.println("Status "+ status);
		System.out.println("Time "+ response.getTime());
		Assert.assertEquals(status, 200);
		System.out.println("Body "+ response.getBody().asPrettyString());
		System.out.println("Status Line "+ response.getStatusLine());
		System.out.println("Header "+ response.getHeader("content-type"));
	}
	@Test
	public void test2() {
		baseURI="https://api.restful-api.dev";
		given().
		//auth().basic().
		get("/objects").
		then().statusCode(200).
		body("id[0]",equalTo("1")).body("size()", equalTo(13)).
		body("name[2]", equalTo("Apple iPhone 12 Pro Max")).
		body("id", hasItems("1","2")).
		log().all();
		
	}
	
	

}
