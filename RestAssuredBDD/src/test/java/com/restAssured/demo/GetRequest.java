package com.restAssured.demo;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetRequest {
	public static void main (String[] args) {
		Response response = RestAssured.get("https://www.dummy.restapiexample.com/api/v1/employees");
		
//		Status Code
		System.out.println("Status Code : " + response.getStatusCode());
		
//		Complete Response
		System.out.println("Complete Response : ");
		System.out.println(response.asPrettyString());
		
//		Response Body
		System.out.println("Response Body : " );
		System.out.println(response.getBody().asPrettyString());
		
//		Status Line
		System.out.println("Status Line : " + response.getStatusLine());
		
	}

}
