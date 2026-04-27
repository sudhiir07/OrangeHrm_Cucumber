package com.infinite.utils;
import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

public class ExcelUtil {

    public static String getCellData(String filePath, String sheetName, int row, int column) {
        try {
            FileInputStream file = new FileInputStream(new File(filePath));
            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet(sheetName);
            Row rows = sheet.getRow(row);
            Cell columns = rows.getCell(column);
            workbook.close();
            return columns.getStringCellValue();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}


