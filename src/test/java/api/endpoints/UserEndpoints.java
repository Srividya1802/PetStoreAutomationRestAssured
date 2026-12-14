package api.endpoints;
import api.endpoints.RoutesURLS;
import api.payloads.UserPayloads;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import net.datafaker.Faker;


//Create to perform CRUD operations
public class UserEndpoints {
//UserPayloads to go the  Userayloads pojo class and create user	
	public static Response createUser(UserPayloads payload) {
		return given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.when()
		.post(RoutesURLS.post_url);
		}
		public static Response readUser(String userName) { //getting username from UserPaloads to read data
		return given()
		.pathParam("username", userName)
		.when()
		.get(RoutesURLS.get_url);
		}
		public static Response updateUser(String userName, UserPayloads payload) {
		return given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.body(payload)
		.when()
		.put(RoutesURLS.update_url);
		}
		public static Response deleteUser(String userName) {
		return given()
		.pathParam("username", userName)
		.when()
		.delete(RoutesURLS.delete_url);
		}
		
		//create Store and end endpoints similar way

}
