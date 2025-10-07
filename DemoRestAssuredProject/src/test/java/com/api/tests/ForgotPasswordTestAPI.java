package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

public class ForgotPasswordTestAPI  {

	@Test(description = "Verifying forgot password...")
	public void forgotPassword() {
		AuthService authService = new AuthService();
		Response response = authService.forgotPassword("qasharanyanr@gmail.com");
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
