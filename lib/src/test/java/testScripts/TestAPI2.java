package testScripts;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class TestAPI2 {
	
	 @Test
		public void getUsers()
		{
		  Response response=given().when().get("https://reqres.in/api/users?page=2");
		  int actualStatus=response.statusCode();
		  Assert.assertEquals(actualStatus,200);
		}
	 
	 @Test
		public void getSingleUser() //It will run first because alphabetically of methods
		{
		  Response response=given().when().get("https://reqres.in/api/users/2");
		  ResponseBody responseBody=response.getBody();
		  
		  String actualResponseBody=responseBody.asString();
		  Assert.assertTrue(actualResponseBody.contains("Janet"));
		}


}
