package com.Example.Tests;

import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class BDDRestAssuredTest {
	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}
	
	@Test
	public void testPostRequestBDD() {
		System.out.println("=== BDD APPROACH ===\n");
		
//		1. Create JSON Object
		JSONObject requestBody = new JSONObject();
		requestBody.put("title","Test Post BDD");
		requestBody.put("body","This is a test post body using BDD");
		requestBody.put("userId",2);
		
		System.out.println("Request Body: " + requestBody.toString());
		
//		BDD Style Test - Given, When, Then
		given()
		.log().all()  // Log Request Details
		.header("Content-Type", "application/json")
		.body(requestBody.toString())
		.when()
		.post("/posts")
		.then().log().all()
		.statusCode(201)
		.contentType("application/json")
		.body("title", equalTo("Test Post BDD"))
		.body("body", equalTo("This is a test post body using BDD"))
		.body("userId", equalTo(2)).body("id", notNullValue())
		.time(lessThan(8000L));
		
		System.out.println("\n== BDD APPROACH COMPLETED ===");


	}

}
