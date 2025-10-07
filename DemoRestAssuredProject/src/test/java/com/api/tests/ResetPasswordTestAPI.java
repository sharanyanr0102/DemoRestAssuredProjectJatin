package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ResetPasswordRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

public class ResetPasswordTestAPI {
	@Test(description = "Verifying reset password...")
	public void resetPassword() {
		LoginRequest loginRequest = new LoginRequest("snravindra", "qwerty");
		AuthService authService = new AuthService();
		Response loginResponse = authService.login(loginRequest);
		LoginResponse loginResponseClass = loginResponse.as(LoginResponse.class);
		String token = loginResponseClass.getToken();
		
		String password = "asdfg";
		ResetPasswordRequest resetPasswordRequest = new ResetPasswordRequest(token, password, password);
		Response resetPasswordResponse = authService.resetPassword(resetPasswordRequest);
		System.out.println(resetPasswordResponse.asPrettyString());
		
	}
}
