package Parsing;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.util.HashMap;
import java.util.HashSet;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.Validatable;
import io.restassured.response.ValidatableResponse;

public class   APIMethodsCall {
	
	public static Response getAPIResponseDatares() {

	 Response response = given() 
	 .accept(ContentType.JSON)
	 .contentType(ContentType.JSON)
	 .when()
	 .get(RootUrl.BaseUrl+RootUrl.PathUrlData);
	return response;
	  
	   
}
	
	public static Response getAPIResponseMetaData() {
		
		Response res = given().contentType(ContentType.JSON).accept(ContentType.JSON).when()
				.get(RootUrl.BaseUrl+RootUrl.PathUrlMetaData);
		
		return res;
		
	}
	}

