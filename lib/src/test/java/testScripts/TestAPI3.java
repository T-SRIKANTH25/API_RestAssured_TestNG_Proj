package testScripts;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class TestAPI3 {
	
	 @Test(priority=1)
		public void getUsers()
		{
		  Response response=given().when().get("https://reqres.in/api/users?page=2");
		  int actualStatus=response.statusCode();
		  Assert.assertEquals(actualStatus,200);
		}
	 
	 @Test(priority=2)
		public void getSingleUser() //It will run first because alphabetically of methods
		{
		  Response response=given().when().get("https://reqres.in/api/users/2");
		  ResponseBody responseBody=response.getBody();
		  
		  String actualResponseBody=responseBody.asString();
		  Assert.assertTrue(actualResponseBody.contains("Janet"));
		}


}
