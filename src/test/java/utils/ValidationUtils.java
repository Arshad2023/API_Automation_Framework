package utils;

import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class ValidationUtils {

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        response.then().assertThat().statusCode(expectedStatusCode);
    }

    public static void validateSchema(Response response, String schemaPath) {
        response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
    }

    public static void validateResponseTime(Response response, long maxTime) {
        response.then().assertThat().time(lessThan(maxTime));
    }

    public static void validateJsonField(Response response, String key, Object expectedValue) {
        response.then().assertThat().body(key, equalTo(expectedValue));
    }
}