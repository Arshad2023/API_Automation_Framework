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

            DataFormatter formatter = new DataFormatter();

            Row header = sheet.getRow(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                Map<String, String> map = new HashMap<>();

                for (int j = 0; j < header.getLastCellNum(); j++) {

                    String key = formatter.formatCellValue(header.getCell(j));

                    String value = formatter.formatCellValue(row.getCell(j));

                    map.put(key, value);
                }

                data.add(map);
            }

            wb.close();
            fis.close();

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

//import org.apache.poi.ss.usermodel.*;
//        import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.FileInputStream;
//import java.util.HashMap;
//import java.util.Iterator;
//import java.util.Map;
//
//public class ExcelUtils {
//
//    private Workbook workbook;
//
//    public ExcelUtils(String filePath) {
//        try {
//            FileInputStream fis = new FileInputStream(filePath);
//            workbook = new XSSFWorkbook(fis);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public Map<String, String> getCompleteTestData(String testCaseName) {
//
//        Map<String, String> finalData = new HashMap<>();
//
//        Sheet masterSheet = workbook.getSheet("Master");
//        Iterator<Row> rows = masterSheet.iterator();
//
//        Row headerRow = rows.next();
//
//        int testCaseCol = -1, dataSheetCol = -1, keyCol = -1;
//
//        // 🔹 Get column indexes
//        for (Cell cell : headerRow) {
//            String colName = cell.getStringCellValue();
//            if (colName.equalsIgnoreCase("testCase"))
//                testCaseCol = cell.getColumnIndex();
//            if (colName.equalsIgnoreCase("testDataSheet"))
//                dataSheetCol = cell.getColumnIndex();
//            if (colName.equalsIgnoreCase("testDataKey"))
//                keyCol = cell.getColumnIndex();
//        }
//
//        String dataSheetName = "";
//        String testDataKey = "";
//
//        // 🔹 Read Master sheet row + store all values
//        while (rows.hasNext()) {
//            Row row = rows.next();
//
//            if (row.getCell(testCaseCol).getStringCellValue().equalsIgnoreCase(testCaseName)) {
//
//                for (int i = 0; i < headerRow.getLastCellNum(); i++) {
//                    String key = headerRow.getCell(i).getStringCellValue();
//                    String value = row.getCell(i).toString();
//                    finalData.put(key, value);   // ✅ store master data
//                }
//
//                dataSheetName = row.getCell(dataSheetCol).getStringCellValue();
//                testDataKey = row.getCell(keyCol).getStringCellValue();
//                break;
//            }
//        }
//
//        // 🔹 Fetch Test Data Sheet
//        Sheet dataSheet = workbook.getSheet(dataSheetName);
//        Iterator<Row> dataRows = dataSheet.iterator();
//
//        Row dataHeader = dataRows.next();
//
//        while (dataRows.hasNext()) {
//            Row row = dataRows.next();
//
//            if (row.getCell(0).getStringCellValue().equalsIgnoreCase(testDataKey)) {
//
//                for (int i = 0; i < dataHeader.getLastCellNum(); i++) {
//                    String key = dataHeader.getCell(i).getStringCellValue();
//                    String value = row.getCell(i).toString();
//                    finalData.put(key, value);   // ✅ merge test data
//                }
//                break;
//            }
//        }
//
//        return finalData;
//    }
//}