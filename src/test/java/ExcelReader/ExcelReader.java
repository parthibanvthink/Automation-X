package ExcelReader;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelReader {
    private Workbook workbook;

    public ExcelReader(String filePath) throws IOException {
        FileInputStream file = new FileInputStream(filePath);
        workbook = WorkbookFactory.create(file);
    }

    public String getCellData(int sheetNumber, int rowNum, int colNum) {

        Sheet sheet = workbook.getSheetAt(sheetNumber);
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);
        return cell.toString();
    }

    public String getSheetData(String sheetName) {
        // Get the specified sheet by name
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException("Sheet with name '" + sheetName + "' does not exist.");
        }

        // Check if the sheet has at least two rows
        if (sheet.getLastRowNum() < 1) {
            throw new IllegalStateException("Sheet '" + sheetName + "' must have at least two rows for keys and values.");
        }

        // Read keys from row 1 and values from row 2
        Row headerRow = sheet.getRow(0);
        Row valueRow = sheet.getRow(1);

        if (headerRow == null || valueRow == null) {
            throw new IllegalStateException("Key row or value row is missing in sheet '" + sheetName + "'.");
        }

        Map<String, Object> jsonData = new HashMap<>();
        int numColumns = headerRow.getPhysicalNumberOfCells();

        for (int i = 0; i < numColumns; i++) {
            Cell keyCell = headerRow.getCell(i);
            Cell valueCell = valueRow.getCell(i);

            if (keyCell != null) {
                String key = keyCell.getStringCellValue();
                Object value = getCellValue(valueCell);
                jsonData.put(key, value);
            }
        }

        // Convert the map to a JSON string
        List<Map<String, Object>> jsonDataList = new ArrayList<>();
        jsonDataList.add(jsonData);
        return convertToJson(jsonDataList);

    }



    public String getData(){
        Sheet sheet = workbook.getSheetAt(1);
        List<Map<String, Object>> jsonData = new ArrayList<>();

        // Read header row
        Row headerRow = sheet.getRow(0);
        String[] headers = new String[headerRow.getPhysicalNumberOfCells()];
        for (int i = 0; i < headers.length; i++) {
            headers[i] = headerRow.getCell(i).getStringCellValue();
        }

        // Read data rows
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            Map<String, Object> rowData = new HashMap<>();
            for (int j = 0; j < headers.length; j++) {
                Cell cell = row.getCell(j);
                rowData.put(headers[j], getCellValue(cell));
            }
            jsonData.add(rowData);
        }

        // Convert to JSON using a separate method
        String jsonOutput = convertToJson(jsonData);
        System.out.println(jsonOutput); // Print JSON output
        return  jsonOutput;
    }

    // Method to get cell value based on type
    public Object getCellValue(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return cell.getNumericCellValue();
            case BOOLEAN: return cell.getBooleanCellValue();
            case FORMULA: return cell.getCellFormula();
            default: return null;
        }
    }

    // Method to convert data to JSON
    public String convertToJson(List<Map<String, Object>> data) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return null; // Return null in case of an error
        }
    }




    public void closeWorkbook() throws IOException {
        workbook.close();
    }
}

