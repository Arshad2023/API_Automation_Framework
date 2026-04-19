package utils;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TokenManager {

    private static String token;

    public static String getToken() {

        if (token == null) {

            String payload = JsonUtils.readJson("src/test/resources/testdata/login.json");

            Response res = given()
                    .baseUri(ConfigReader.get("baseUrl"))
                    .contentType("application/json")
                    .body(payload)
                    .when()
                    .post("/login");

            token = res.jsonPath().getString("token");
        }

        return token;
    }
}