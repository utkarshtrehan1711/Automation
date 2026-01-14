package test;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;
import java.util.*;

public class PatchDelete {
	public void test1() {
	
	JSONObject data=new JSONObject();
	data.put("year", "2025");
	data.put("price", "145006");
	data.put("Hard disk size", "2 TB");
	data.put("CPU model", "Intel");
	
	//Outer
	JSONObject request=new JSONObject();
	request.put("name", "Samsung S24 ultra");
	request.put("data", data);
	data.toJSONString();
	baseURI="https://api.restful-api.dev";
	given().header("Content-Type","application/json").contentType(ContentType.JSON).accept(ContentType.JSON).
	body(request.toJSONString()).
	when().
	put("objects/7").
	then().statusCode(anyOf(is(200),is(201))).log().all();

}
	@Test
	public void delete() {
		
		baseURI="https://api.restful-api.dev";
		given().when().delete("/objects/7").then().statusCode(204).log().all();
	}
}
