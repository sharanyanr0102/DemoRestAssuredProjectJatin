package com.api.base;

import com.api.models.request.UserProfileRequest;

import io.restassured.response.Response;

public class UserManagementService extends BaseService {
	private static final String BASE_PATH = "/api/users/";
	
	public Response getProfile(String token)	{
		setAuthorisationToken(token);
		return getRequest(BASE_PATH+"profile");
	}
	
	public Response updateProfile(String token, UserProfileRequest user)	{
		setAuthorisationToken(token);
		return putRequest(BASE_PATH+"profile", user);
	}
	
	
}