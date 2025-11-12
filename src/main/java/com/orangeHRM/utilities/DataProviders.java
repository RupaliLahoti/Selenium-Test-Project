package com.orangeHRM.utilities;

import java.util.List;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	private static final String FILE_PATH = System.getProperty("user.dir")+"/src/test/resources/testdata/TestData.xlsx";
	
	@DataProvider(name="validlogindata")
	public static Object[][] validLoginData(){
		return getSheetData("ValidLoginData");
	}
	
	@DataProvider(name="invalidlogindata")
	public static Object[][] invalidLoginData(){
		return getSheetData("ValidLoginData");
	}
	
	private static Object[][] getSheetData(String sheetname){
		List<String[]> sheetdata=ExcelReaderUtility.getSheetData(FILE_PATH, sheetname);
		Object[][] data=new Object[sheetdata.size()][sheetdata.get(0).length];
		
		for(int i=0;i<sheetdata.size();i++) {
			data[i]=sheetdata.get(i);
		}
		return data;
	}

}
