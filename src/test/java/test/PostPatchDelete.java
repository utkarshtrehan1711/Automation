package test;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import java.util.*;

public class PostPatchDelete {
	@Test
	public void test1() {
		//Inner data
		JSONObject data=new JSONObject();
		data.put("year", "2024");
		data.put("price", "145000");
		data.put("Hard disk size", "1 TB");
		data.put("CPU model", "Intel Core i9");
		
		//Outer
		JSONObject request=new JSONObject();
		request.put("name", "Samsung S24");
		request.put("data", data);
		data.toJSONString();
		baseURI="https://api.restful-api.dev";
		given().header("Content-Type","application/json").contentType(ContentType.JSON).accept(ContentType.JSON).
		body(request.toJSONString()).
		when().
		post("/objects").
		then().statusCode(anyOf(is(200),is(201))).log().all();
		
	}
}
