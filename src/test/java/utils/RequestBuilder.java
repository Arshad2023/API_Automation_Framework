package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class RequestBuilder {

    public static RequestSpecification getRequestSpec(String authType) {

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getBaseUrl())
                .setContentType(ContentType.JSON);

        if (authType == null) authType = "NONE";



        switch (authType.toUpperCase()) {

            case "API_KEY":
                //CHnaged added
                builder.addHeader("x-api-key", ConfigReader.get("apiKey"));
                break;

            case "BEARER":
                builder.addHeader("Authorization", "Bearer " + TokenManager.getToken());
                break;

            case "BASIC":
                return given()
                        .auth()
                        .preemptive()
                        .basic("username", "password")
                        .spec(builder.build());

            case "NONE":
                break;

            default:
                throw new IllegalArgumentException("Invalid Auth Type: " + authType);
        }

        return builder.build();
    }
}