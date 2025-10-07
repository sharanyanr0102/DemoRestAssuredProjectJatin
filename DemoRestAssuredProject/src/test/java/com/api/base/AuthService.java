package com.api.base;

import java.util.HashMap;

import com.api.models.request.LoginRequest;
import com.api.models.request.ResetPasswordRequest;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class AuthService extends BaseService {
	private static final String BASE_PATH = "/api/auth/";
	
	public Response login(LoginRequest payload)	{
		return postRequest(BASE_PATH+"login", payload);
	}
	
	public Response signup(SignUpRequest payload)	{
		return postRequest(BASE_PATH+"signup", payload);
	}
	
	public Response resetPassword(ResetPasswordRequest payload)	{
		setAuthorisationToken(payload.getToken());
		return postRequest(BASE_PATH+"reset-password", payload);
	}
	
	public Response forgotPassword(String email)	{
		HashMap<String, String> payload = new HashMap<String, String>();
		payload.put("email", email);
		return postRequest(BASE_PATH+"forgot-password", payload);
	}
}