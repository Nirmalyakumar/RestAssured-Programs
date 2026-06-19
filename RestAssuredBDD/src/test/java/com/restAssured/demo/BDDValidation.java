package com.restAssured.demo;

import static io.restassured.RestAssured.*;

public class BDDValidation {
	public static void main (String[] args) {
		given()
		.when()
		.get("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log().all();
	}

}
