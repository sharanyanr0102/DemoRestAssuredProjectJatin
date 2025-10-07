package com.api.base;

import com.api.filters.LoggingFilter;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService {

	private static final String BASE_URL = "http://64.227.160.186:8080";
//	private static final String BASE_URL = "https://swift.techwithjatin.com";
	private RequestSpecification requestSpecification;
	
	static
	{
		RestAssured.filters(new LoggingFilter());
	}

	public BaseService() {
		requestSpecification = RestAssured.given().baseUri(BASE_URL);
	}

	protected Response postRequest(String endpoint, Object payload) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
	}
	
	protected Response putRequest(String endpoint, Object payload) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).put(endpoint);
	}
	
	protected Response getRequest(String endpoint) {
		return requestSpecification.get(endpoint);
	}
	
	protected void setAuthorisationToken(String token) {
		requestSpecification.header("Authorization", "Bearer "+token);
	}

}