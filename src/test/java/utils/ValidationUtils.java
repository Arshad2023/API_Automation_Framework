package utils;

import com.aventstack.extentreports.ExtentTest;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.json.JSONException;
import org.skyscreamer.jsonassert.JSONAssert;
import org.testng.Assert;
import reports.ExtentManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class ValidationUtils {

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();

        LoggerUtil.log.info("Status Code: " + actualStatusCode);

        try {
            response.then().assertThat().statusCode(expectedStatusCode);
            ExtentManager.test.get().pass(
                    "Status Code Validation Passed: " + actualStatusCode
            );
        } catch (AssertionError e) {
            ExtentManager.test.get().fail(
                    "Status Code Validation Failed: Expected " + expectedStatusCode +
                            " but got " + actualStatusCode
            );
            throw e;
        }
    }
    public static void validateJsonFields(Response res, Map<String, Object> expectedData, ExtentTest test) {

        JsonPath js = res.jsonPath();
        boolean isFailed = false;

        for (String key : expectedData.keySet()) {

            Object actual = js.get(key);
            Object expected = expectedData.get(key);

            try {
                Assert.assertEquals(actual, expected);

                // Pass log in Extent Report
                test.pass("✅ Validation Passed | Key: " + key +
                        " | Expected: " + expected +
                        " | Actual: " + actual);

            } catch (AssertionError e) {

                isFailed = true;

                // Fail log in Extent Report
                test.fail("❌ Validation Failed | Key: " + key +
                        " | Expected: " + expected +
                        " | Actual: " + actual);

                // Optional: attach response
                test.info("Response: " + res.asPrettyString());
            }
        }

        // Final assertion to fail test after all validations
        if (isFailed) {
            Assert.fail("One or more JSON field validations failed. Check Extent Report for details.");
        }
    }

    public static void validateSchema(Response response, String schemaPath) {
        LoggerUtil.log.info("Validating schema: " + schemaPath);

        try {
            response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
            ExtentManager.test.get().pass(
                    "Schema Validation Passed: " + schemaPath
            );
        } catch (AssertionError e) {
            ExtentManager.test.get().fail(
                    "Schema Validation Failed: " + schemaPath
            );
            throw e;
        }
    }

    public static void validateResponseTime(Response response, long maxTime) {
        long actualTime = response.getTime();

        LoggerUtil.log.info("Response Time: " + actualTime + " ms");

        try {
            response.then().assertThat().time(lessThan(maxTime));
            ExtentManager.test.get().pass(
                    "Response Time Validation Passed: " + actualTime + " ms < " + maxTime + " ms"
            );
        } catch (AssertionError e) {
            ExtentManager.test.get().fail(
                    "Response Time Validation Failed: " + actualTime + " ms > " + maxTime + " ms"
            );
            throw e;
        }
    }
    public static void validateFullJson(Response response, String filePath) throws IOException {

        String actualJson = response.asString();
        String expectedJson = new String(
                Files.readAllBytes(Paths.get("src/test/resources/" + filePath))
        );
        LoggerUtil.log.info("Full JSON Validation Started");

        try {
            JSONAssert.assertEquals(expectedJson, actualJson, true);

            ExtentManager.test.get().pass("Full JSON Validation Passed");
        } catch (AssertionError e) {
            ExtentManager.test.get().fail("Full JSON Validation Failed");
            throw e;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
    public static void validateJsonField(Response response, String key, Object expectedValue) {
        Object actualValue = response.jsonPath().get(key);

        LoggerUtil.log.info("Validating JSON Field -> " + key +
                " | Expected: " + expectedValue +
                " | Actual: " + actualValue);

        try {
            response.then().assertThat().body(key, equalTo(expectedValue));
            ExtentManager.test.get().pass(
                    "JSON Field Validation Passed: " + key + " = " + actualValue
            );
        } catch (AssertionError e) {
            ExtentManager.test.get().fail(
                    "JSON Field Validation Failed: " + key +
                            " | Expected: " + expectedValue +
                            " | Actual: " + actualValue
            );
            throw e;
        }
    }
}