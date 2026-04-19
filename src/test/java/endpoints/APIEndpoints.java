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