package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.*;

public class ExcelUtils {

    static String path = "src/test/resources/testdata/API_TestData.xlsx";

    public static List<Map<String, String>> getTestData(String sheetName) {
        List<Map<String, String>> data = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(new File(path));
            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheet(sheetName);

            Row header = sheet.getRow(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                Map<String, String> map = new HashMap<>();

                for (int j = 0; j < header.getLastCellNum(); j++) {
                    map.put(header.getCell(j).toString(),
                            row.getCell(j).toString());
                }
                data.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public static Map<String, String> getPayload(String key) {
        List<Map<String, String>> payloads = getTestData("Payloads");

        for (Map<String, String> row : payloads) {
            if (row.get("Key").equals(key)) {
                return row;
            }
        }
        return null;
    }
}