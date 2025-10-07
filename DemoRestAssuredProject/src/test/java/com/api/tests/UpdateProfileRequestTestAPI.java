package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.UserProfileRequest;
import com.api.models.request.UserProfileRequest.Builder;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UpdateProfileRequestTestAPI {
	@Test(description = "Verifying get profile...")
	public void login() {
		AuthService authService = new AuthService();
		LoginRequest loginRequest = new LoginRequest("snravindra", "qwerty");
		Response response = authService.login(loginRequest);
		LoginResponse loginResponse = response.as(LoginResponse.class);
		String token = loginResponse.getToken();
		System.out.println(token);
		
		Builder builder = new UserProfileRequest.Builder();
		UserProfileRequest userProfileRequest = builder.firstName("Sharanya").lastName("N R").email("qasharanyanr@gmail.com").mobileNumber("7795587849").build();
		UserManagementService userManagementService = new UserManagementService();
		Response responseUpdateUser = userManagementService.updateProfile(token, userProfileRequest);
		System.out.println(responseUpdateUser.asPrettyString());
		
	}
}
