
package utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtility {
    private Workbook workbook;
    private Sheet sheet;
    private static final String filePath ="./src/main/resources/Data.xlsx";
    private String sheetName="Sheet3";

    public void loadExceFileAndSheet() {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            fis.close();
            if (sheet == null)
                throw new RuntimeException("Sheet not found: " + sheetName);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load Excel file", e);
        }
    }

    public int getTotalNumberOfRows() {
        loadExceFileAndSheet();
        return sheet.getPhysicalNumberOfRows();
    }

    public int getTotalNumberOfColumns() {
        loadExceFileAndSheet();
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(int rowNum, int colNum) {
        loadExceFileAndSheet();
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
    }

    public List<String> readColumnWiseData(int columnIndex){
        List<String> list = new ArrayList<>();
        int totalRows = getTotalNumberOfRows();
        int rowColumns = 0;
        for (int i = 1 ; i < totalRows ; i++)
            list.add(getCellData(i, rowColumns));
        return list;
    }

    public void closeWorkbook() throws IOException {
        if (workbook != null) {
            workbook.close();
        }
    }
}