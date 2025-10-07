package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class GetProfileRequestTestAPI {
	@Test(description = "Verifying get profile...")
	public void login() {
		AuthService authService = new AuthService();
		LoginRequest loginRequest = new LoginRequest("snravindra", "qwerty");
		Response response = authService.login(loginRequest);
		LoginResponse loginResponse = response.as(LoginResponse.class);
		String token = loginResponse.getToken();
		System.out.println(token);
		UserManagementService userManagementService = new UserManagementService();
		response = userManagementService.getProfile(token);
		System.out.println(response.asPrettyString());
		
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse);
	}
}
