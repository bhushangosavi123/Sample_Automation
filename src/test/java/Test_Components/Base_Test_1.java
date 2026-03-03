package Test_Components;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Base_Test_1 {
	
	
	
	public List<HashMap<String, String>> getjsondata() throws IOException
	{
		//COnvert FIle into list of String
		String jsoncontent = FileUtils.readFileToString(new File("C:\\Users\\bhushgos\\eclipse-workspace\\Test_Automation\\src\\main\\java\\Data\\Data.json"));
		//Convert String into Hashmap
		
		ObjectMapper mapper = new ObjectMapper();
	List<HashMap<String,String>> data = mapper.readValue(jsoncontent, new TypeReference<List<HashMap<String, String>>>() {});
		return data;
		
	}
	
	
	
	
	public List<HashMap<String, String>> getExcelData(String filePath, String sheetName)
	        throws IOException {

List<HashMap<String, String>> dataList = new ArrayList<>();

    FileInputStream fis = new FileInputStream(new File(filePath));
    XSSFWorkbook workbook = new XSSFWorkbook(fis);
    XSSFSheet sheet = workbook.getSheet(sheetName);

    XSSFRow headerRow = sheet.getRow(0); // First row contains headers
    int rows = sheet.getPhysicalNumberOfRows();
    int cols = headerRow.getLastCellNum();

    for (int i = 1; i < rows; i++) {  // Start after header row
    	XSSFRow dataRow = sheet.getRow(i);
        HashMap<String, String> data = new HashMap<>();

        for (int j = 0; j < cols; j++) {
            String key = headerRow.getCell(j).getStringCellValue();  // Column header
            String value = dataRow.getCell(j).getStringCellValue();   // Row data
            data.put(key, value);
        }

        dataList.add(data);
    }

    workbook.close();
    return dataList;
}

	    
	    
	    
	    
	    
	    
	}

