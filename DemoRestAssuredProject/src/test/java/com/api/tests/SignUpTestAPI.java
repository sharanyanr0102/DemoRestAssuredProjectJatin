package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.request.SignUpRequest;
import com.api.models.request.SignUpRequest.Builder;
import com.api.models.response.LoginResponse;
import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class SignUpTestAPI {

	@Test(description = "Verifying sign up...")
	public void signUp() {
		AuthService authService = new AuthService();

		Faker faker = new Faker();

		Builder builder = new SignUpRequest.Builder();
		builder.firstName(faker.name().firstName());
		builder.lastName(faker.name().lastName());
		builder.email(faker.internet().emailAddress());
		builder.password(faker.internet().password(8, 12));
		builder.phone(faker.numerify("9#########"));
		builder.username(faker.name().username());
		
		SignUpRequest signUpRequest = builder.build();
		System.out.println(signUpRequest);
		Response response = authService.signup(signUpRequest);
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
