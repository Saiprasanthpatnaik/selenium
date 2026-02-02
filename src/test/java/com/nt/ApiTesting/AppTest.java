package com.nt.ApiTesting;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static io.restassured.RestAssured.*;


import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
	@Test
	public void getApi() {
	given()
	.when()
	    .get("https://jsonplaceholder.typicode.com/users/1")
	.then()
	    .statusCode(200)
	    .body("id", equalTo(1))
	    .body("email", notNullValue());
	}
	 @Test
	    public void createPostAPITest() {

	        String requestBody = "{\n" +
	                "  \"title\": \"API Testing\",\n" +
	                "  \"body\": \"Learning POST API\",\n" +
	                "  \"userId\": 1\n" +
	                "}";

	        given()
	            .header("Content-Type", "application/json")
	            .body(requestBody)
	        .when()
	            .post("https://jsonplaceholder.typicode.com/posts")
	        .then()
	            .statusCode(201)
	            .body("id", notNullValue())
	            .body("title", equalTo("API Testing"));
	    }
}

