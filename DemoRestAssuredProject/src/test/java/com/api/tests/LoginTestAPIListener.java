package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

@Listeners(com.api.listeners.TestListener.class)
public class LoginTestAPIListener  {

	@Test(description = "Verifying login...")
	public void login() {
//		RestAssured.baseURI = "http://64.227.160.186:8080";

//		Response response = RestAssured.given().baseUri("http://64.227.160.186:8080").header("Content-Type", "application/json").body("{\"username\": \"snravindra\",\"password\": \"qwerty\"}").post("/api/auth/login");
		
		AuthService authService = new AuthService();
		
		LoginRequest loginRequest = new LoginRequest("snravindra", "qwerty");
		
		Response response = authService.login(loginRequest);
		
		LoginResponse loginResponse = response.as(LoginResponse.class);
		
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());

		Assert.assertEquals(loginResponse.getEmail(), "snravindra0102@gmail.com");
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println(response.asPrettyString());
	}
}
