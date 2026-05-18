package tests;

import base.BaseTest;
import endpoints.APIEndpoints;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import reports.ExtentManager;
import utils.DataProviderUtils;
import utils.ExcelUtils;
import utils.LoggerUtil;
import utils.ValidationUtils;

import java.io.IOException;
import java.util.Map;

public class APITest extends BaseTest {
    @Test(dataProvider = "apiData", dataProviderClass = DataProviderUtils.class)
    public void runTests(Map<String, String> data) throws IOException {

        // ✅ Thread-safe Extent Test
        ExtentManager.test.set(
                ExtentManager.extent.createTest(
                        data.get("TC_ID") + " : " + data.get("Description"))
        );
        try {
            String method = data.get("Method");
            String endpoint = data.get("Endpoint");
            String key = data.get("Payload_Key");
            int expectedStatus = (int) Double.parseDouble(data.get("ExpectedStatus"));

            // 🔹 Build Payload
            JSONObject json = new JSONObject();
            if (!key.equalsIgnoreCase("NA")) {
                Map<String, String> payload = ExcelUtils.getPayload(key);
                payload.remove("Key");
                json = new JSONObject(payload);
            }

            LoggerUtil.log.info(Thread.currentThread().getName() + " - Request: " + json);
            String authType = data.get("AuthType");
            // 🔹 Execute API
            Response res = APIEndpoints.execute(
                    method,
                    endpoint,
                    json.toString(),
                    authType
            );

            LoggerUtil.log.info(Thread.currentThread().getName() + " - Response: " + res.asString());

            // ✅ 1. Status Code Validation
            ValidationUtils.validateStatusCode(res, expectedStatus);
            ExtentManager.test.get().pass("Status Code Validation Passed: " + expectedStatus);
            ExtentManager.test.get().pass("Response " + res);

            // ✅ 2. Schema Validation
            String schema = data.get("Schema");
            if (schema != null && !schema.equalsIgnoreCase("NA")) {
                ValidationUtils.validateSchema(res, "schemas/" + schema);
                ExtentManager.test.get().pass("Schema Validation Passed: " + schema);
            }

            // ✅ 3. JSON Field Validation
            String jsonPath = data.get("JsonPath");
            String expectedValue = data.get("ExpectedValue");

            if (!jsonPath.equalsIgnoreCase("NA")) {
                ValidationUtils.validateJsonField(res, jsonPath, expectedValue);
                ExtentManager.test.get().pass("Validation Passed: " + jsonPath);
            }
            // 4. Response Time Validation
            String time = data.get("ResponseTime");
            if (time != null && !time.equalsIgnoreCase("NA")) {
                long expectedTime = (long) Double.parseDouble(time);
                ValidationUtils.validateResponseTime(res, expectedTime);
            }

            // 5. Full JSON Validation
//            String jsonFileName = data.get("ExpectedJsonFile");
//            if (jsonFileName != null && !jsonFileName.equalsIgnoreCase("NA")) {
//                ValidationUtils.validateFullJson(res, jsonFileName);
//            }
        } catch (Exception e) {
            ExtentManager.test.get().fail("Exception occurred: " + e.getMessage());
            LoggerUtil.log.error("Exception in testcase " + data.get("TC_ID"), e);
            throw e;
        }
    }
}