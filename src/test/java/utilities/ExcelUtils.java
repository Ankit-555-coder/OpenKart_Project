package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;

/**
 * Excel Utility for reading, writing, and coloring Excel files.
 * Supports automatic row/cell creation and error handling.
 * Framework-ready for Selenium + TestNG data-driven testing.
 */
public class ExcelUtils {

    private final String path;

    // ✅ Constructor to initialize Excel file path
    public ExcelUtils(String path) {
        this.path = path;
    }

    // ✅ Get total rows in a sheet
    public int getRowCount(String sheetName) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("❌ Sheet '" + sheetName + "' not found in file: " + path);

            return sheet.getLastRowNum();
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("❌ Excel file not found at: " + path);
        }
    }

    // ✅ Get total number of cells in a given row
    public int getCellCount(String sheetName, int rowNum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("❌ Sheet '" + sheetName + "' not found in file: " + path);

            XSSFRow row = sheet.getRow(rowNum);
            if (row == null) return 0;

            return row.getLastCellNum();
        }
    }

    // ✅ Read cell data (handles missing row/cell gracefully)
    public String getCellData(String sheetName, int rowNum, int cellNum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("❌ Sheet '" + sheetName + "' not found in file: " + path);

            XSSFRow row = sheet.getRow(rowNum);
            if (row == null) return "";

            XSSFCell cell = row.getCell(cellNum);
            if (cell == null) return "";

            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);
        }
    }

    // ✅ Write data into a cell — creates missing rows/cells automatically
    public void setCellData(String sheetName, int rowNum, int cellNum, String data) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("❌ Sheet '" + sheetName + "' not found in file: " + path);

            XSSFRow row = sheet.getRow(rowNum);
            if (row == null)
                row = sheet.createRow(rowNum);

            XSSFCell cell = row.getCell(cellNum);
            if (cell == null)
                cell = row.createCell(cellNum);

            cell.setCellValue(data);

            try (FileOutputStream fo = new FileOutputStream(path)) {
                workbook.write(fo);
            }
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("❌ Unable to open Excel file for writing: " + path);
        }
    }

    // ✅ Fill a cell with a given background color — creates cell if missing
    public void fillColor(String sheetName, int rowNum, int cellNum, IndexedColors color) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("❌ Sheet '" + sheetName + "' not found in file: " + path);

            XSSFRow row = sheet.getRow(rowNum);
            if (row == null)
                row = sheet.createRow(rowNum);

            XSSFCell cell = row.getCell(cellNum);
            if (cell == null)
                cell = row.createCell(cellNum);

            CellStyle style = workbook.createCellStyle();
            style.setFillForegroundColor(color.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cell.setCellStyle(style);

            try (FileOutputStream fo = new FileOutputStream(path)) {
                workbook.write(fo);
            }
        }
    }

    // ✅ Shortcut color methods for convenience
    public void fillGreen(String sheetName, int rowNum, int cellNum) throws IOException {
        fillColor(sheetName, rowNum, cellNum, IndexedColors.BRIGHT_GREEN);
    }

    public void fillRed(String sheetName, int rowNum, int cellNum) throws IOException {
        fillColor(sheetName, rowNum, cellNum, IndexedColors.RED);
    }
}