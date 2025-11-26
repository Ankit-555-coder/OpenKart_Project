package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class dataproviders {

	//Data provider 1
	@DataProvider(name="Logindata")
	public String [][] getData() throws IOException{
		String path = ".//TestData//Login_Testdata.xlsx";
		ExcelUtils excel = new ExcelUtils(path);
		int totalrows= excel.getRowCount("Sheet1");
		int totalcols = excel.getCellCount("Sheet1", 1);
		
		String Logindata[][] = new String[totalrows][totalcols];
		
		for(int i=1;i<=totalrows;i++) {
			for(int j =0;j<totalcols;j++) {
				Logindata[i-1][j]= excel.getCellData("Sheet1", i, j);//1,0
			}
		}
		
	return Logindata;
	}
	
	//Data provider 2
	
	//Data provider 3
	
	
}
