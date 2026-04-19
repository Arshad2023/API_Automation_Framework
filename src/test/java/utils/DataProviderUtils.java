package utils;

import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public class DataProviderUtils {

    @DataProvider(name = "apiData", parallel = true)
    public static Object[][] getData() {

        List<Map<String, String>> dataList = ExcelUtils.getTestData("TestCases");

        return dataList.stream()
                .filter(data -> data.get("Run").equalsIgnoreCase("Y"))
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }
}