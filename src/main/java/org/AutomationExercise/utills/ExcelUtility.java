package org.AutomationExercise.utills;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExcelUtility {

    private String filePath;
    private Workbook workbook;

    // Constructor → load Excel file
    public ExcelUtility(String filePath) {
        this.filePath = filePath;
        try (FileInputStream fi = new FileInputStream(filePath)) {
            workbook = new XSSFWorkbook(fi);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Convert sheet into List of Maps (best for Data Driven Testing)
    public List<Map<String, String>> getDataAsList(String sheetName) {
        System.out.println(sheetName);
        List<Map<String, String>> dataList = new ArrayList<>();
        Sheet sheet = workbook.getSheet(sheetName);

        // First row = headers
        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getLastCellNum();

        // Loop through rows
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            Map<String, String> dataMap = new LinkedHashMap<>();

            for (int j = 0; j < colCount; j++) {
                String key = headerRow.getCell(j).getStringCellValue();
                Cell cell = row.getCell(j);

                String value ="";

                if (cell != null) {
                    value = cell.toString();
                }
                   else {
                       value = "";
                    }

                dataMap.put(key, value);
            }
            dataList.add(dataMap);
        }
        return dataList;
    }
}
