package endpoints;

import io.restassured.response.Response;
import utils.RequestBuilder;

import static io.restassured.RestAssured.given;

public class APIEndpoints {

    public static Response execute(String method, String endpoint, String body, String authType) {

        switch (method.toUpperCase()) {

            case "GET":
                return given()
                        .spec(RequestBuilder.getRequestSpec(authType))
                        .get(endpoint);

            case "POST":
                return given()
                        .spec(RequestBuilder.getRequestSpec(authType))
                        .body(body)
                        .post(endpoint);

            case "PUT":
                return given()
                        .spec(RequestBuilder.getRequestSpec(authType))
                        .body(body)
                        .put(endpoint);

            case "DELETE":
                return given()
                        .spec(RequestBuilder.getRequestSpec(authType))
                        .delete(endpoint);

            default:
                throw new RuntimeException("Invalid Method");
        }
    }
}

//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import static io.restassured.RestAssured.*;
//        import static org.hamcrest.Matchers.*;
//
//        import org.testng.annotations.Test;
//
//public class CompleteAPITest {
//
//    @Test
//    public void validateUserAPI() {
//
//        RestAssured.baseURI = "https://reqres.in";
//
//        Response res =
//                given()
//                        .log().all() // Log request
//                        .header("Content-Type", "application/json") // Header
//                        .queryParam("page", 2) // Query param
//                        .pathParam("id", 2) // Path param
//
//                        .when()
//                        .get("/api/users/{id}") // API call
//
//                        .then()
//                        .log().all() // Log response
//                        .statusCode(200) // Status validation
//                        .header("Content-Type", containsString("application/json")) // Header validation
//                        .body("data.id", equalTo(2)) // Body validation
//                        .body("data.first_name", notNullValue()) // Field check
//                        .body("data.email", containsString("@")) // Pattern check
//                        .time(lessThan(3000L)) // Response time validation
//                        .extract()
//                        .response(); // Extract response
//
//        // Additional validation using Response object
//        String email = res.jsonPath().getString("data.email");
//        System.out.println("Extracted Email: " + email);
//    }
//}