package Parsing;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.util.HashMap;
import java.util.HashSet;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.response.Validatable;
import io.restassured.response.ValidatableResponse;

public class ParsingPractice {

	// @SuppressWarnings("unlikely-arg-type")
	@Test(priority = 1)
	public void DataAPI() {
		// @SuppressWarnings("unchecked")
//				Response response =  given()
//		                .contentType(ContentType.JSON)
//		                .when()
//		                .get(RootUrl.BaseUrl+RootUrl.PathUrlData)
//		                
//		                .then()
//		                .statusCode(200)
//		                .log().all()
//		                .body(matchesJsonSchemaInClasspath("propertylistings.json"))
//		                //.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("propertylistings.json"))
//		                
//		                .extract().response();

		Response response = APIMethodsCall.getAPIResponseDatares().then().statusCode(200).contentType(ContentType.JSON)
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("propertylistings.json"))
				.log().all().extract().response();

		HashSet<String> UniqueId = new HashSet<>();
		HashSet<String> UniqueIdnonmatch = new HashSet<>();
		HashMap<String, String> TitleName = new HashMap<>();
		// boolean found = false;
		// int uniquePropertidCount=0;

		// JSONObject root =new JSONObject(response.asString());

		JSONArray root1 = new JSONArray(response.asString());

		for (int i = 0; i < root1.length(); i++) {

			JSONObject DeatilsOBJ = root1.getJSONObject(i);

			String propertyIdobj = DeatilsOBJ.optString("propertyId");
			System.out.println("The PropertyId is:" + propertyIdobj);

			String titleobj = DeatilsOBJ.getString("title");
			System.out.println("The title of the property:" + titleobj);

			JSONObject locationobj = DeatilsOBJ.getJSONObject("location");
			String cityname = locationobj.optString("city");

			System.out.println("The location of the property id:" + cityname);

			JSONObject localityObj = locationobj.getJSONObject("locality");
			int idobj = localityObj.getInt("id");
			System.out.println("The id of the property:" + idobj);

			String nameobj = localityObj.getString("name");
			System.out.println("The name of the proeprty:" + nameobj);

			JSONObject detailsobj = DeatilsOBJ.getJSONObject("details");

			JSONArray configurationarray = detailsobj.getJSONArray("configuration");
			for (int j = 0; j < configurationarray.length(); j++) {
				// JSONObject configurationobj=configurationarray.getJSONObject(j);
				String PropertyConfiguration = configurationarray.optString(j);
				System.out.println("The configuration of the property is:" + PropertyConfiguration);
			}

//		        if(propertyIdobj.isEmpty()) {
//		        	System.out.println("The proeprty id is showing blank");
//		        }
//		        else {
//		        	UniqueId.add(propertyIdobj) ;
//		        }
//		        

			if (propertyIdobj.isEmpty()) {
				System.out.println("The property id is showing blank");
				Assert.assertFalse(propertyIdobj.isEmpty(), "❌ Property ID is blank");
			} else if (UniqueId.contains(propertyIdobj)) {
				UniqueIdnonmatch.add(propertyIdobj);
				//Assert.assertTrue(UniqueIdnonmatch.isEmpty(), "❌ Duplicate property IDs found: " + UniqueIdnonmatch);
				System.out.println("Duplicate PropertyId found: " + propertyIdobj);
			} else {
				UniqueId.add(propertyIdobj);
				//Assert.assertTrue(uniquePropertidCount > 0, "❌ No unique property IDs found");
				System.out.println("Unique PropertyId added: " + propertyIdobj);
			}

			TitleName.put(propertyIdobj, titleobj.trim());

		}

		int uniquePropertidCount1 = UniqueId.size();

		System.out.println("The unique proeprty count is:" + uniquePropertidCount1);

		int uniqueNonMatchPropertidCount = UniqueIdnonmatch.size();
		System.out.println("The count of duplicate property id:" + uniqueNonMatchPropertidCount);

		if (UniqueId.contains("102")) {
			Assert.assertTrue(UniqueId.contains("102"), "❌ Property ID 102 not found");
			System.out.println("The proeprty id is matche");

		} else {
			System.out.println("The proeprty id is notmatche");
		}

//		        if(found) {
//		        	System.out.println("The title is match with the value");
//		        	
//		        }

		if (TitleName.containsValue("Duplicate Luxury Apartment")) {
			System.out.println("✅ Found a property with title Duplicate Luxury Apartment");
			

		} else {
			System.out.println("❌ No property found with title Luxury Apartment");
		}

		// System.out.println("The title in hasM:"+TitleName);

	}

//			public void MetaData() {
//				Response res = APIPoints.APIResponseData()
//			}

	@Test(priority = 2)
	public void MetaDataParsing() {

		Response res = APIMethodsCall.getAPIResponseMetaData().then().statusCode(200).contentType(ContentType.JSON)
				.log().all().extract().response();

		JSONObject root2 = new JSONObject(res.asString());

		int totalPagesobj = root2.getInt("totalPages");
		System.out.println("The Total Page is:" + totalPagesobj);
		
		JSONObject filtersobj= root2.getJSONObject("filters");
		String cityobj = filtersobj.getString("city");
		System.out.println("The city name is:"+cityobj);
		
		Assert.assertTrue(totalPagesobj > 0, "❌ totalPages is 0 or missing");

		Assert.assertFalse(cityobj.isEmpty(), "❌ City name is empty");
		
		JSONArray categoryarr=filtersobj.getJSONArray("category");
		for(int k=0;k<categoryarr.length();k++) {
			String categoryname=categoryarr.optString(k);
			System.out.println("The category of the proeprty is:"+categoryname);
			Assert.assertFalse(categoryname.isEmpty(), "❌ Category at index " + k + " is empty");
			
			
			if(categoryname.isEmpty()) {
			System.out.println("The categoryname is showing empty");
			}else {
				System.out.println("It's showing that it has an value.");
			}
		}
	}

}
