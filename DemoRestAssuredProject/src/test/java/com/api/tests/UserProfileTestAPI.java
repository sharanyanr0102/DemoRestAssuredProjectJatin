package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.UserProfileRequest;
import com.api.models.request.UserProfileRequest.Builder;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UserProfileTestAPI  {

	@Test(description = "Verifying user profile...")
	public void userProfile() {
		LoginRequest loginRequest = new LoginRequest("snravindra", "qwerty");
		AuthService authService = new AuthService();
		Response loginResponse = authService.login(loginRequest);
		
		System.out.println(loginResponse.asPrettyString());
		LoginResponse loginResponseClass = loginResponse.as(LoginResponse.class);
		String token = loginResponseClass.getToken();
		UserManagementService userManagementService = new UserManagementService();
		/*
		
		Response profile = userManagementService.getProfile(token);
		System.out.println(profile.asPrettyString());
		UserProfileResponse userProfileResponse = profile.as(UserProfileResponse.class);
		System.out.println(userProfileResponse);
		*/
		
//		/*
		Builder builder = new UserProfileRequest.Builder();
		builder.email("snravindra0102@gmail.com");
		builder.firstName("SN");
		builder.lastName("Ravindra");
		builder.mobileNumber("8888888888");
		
		UserProfileRequest userProfileRequest = builder.build();
		
		Response updateProfileResponse = userManagementService.updateProfile(token,userProfileRequest);
//		System.out.println(updateProfileResponse.asPrettyString());
		UserProfileResponse userProfileResponse = updateProfileResponse.as(UserProfileResponse.class);
//		System.out.println(userProfileResponse);
		
		Response profile = userManagementService.getProfile(token);
		System.out.println(profile.asPrettyString());
//		*/
	}
	
}
