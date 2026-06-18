package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	//Data Provider
	@DataProvider(name="LoginData")
	public String[][]getData() throws Throwable
	{
		String path = ".\\testData\\LoginDetails.xlsx";
		
		ExcelUtility xlutil = new ExcelUtility(path);
		
		int totalrow = xlutil.getRowCount("Sheet1");
		int totalcol = xlutil.getCellCount("Sheet1", 1);
			
		String logindata[][]= new String[totalrow][totalcol];
		
		for(int i=1;i<=totalrow;i++)
		{
			for(int j=0;j<totalcol;j++)
			{
				logindata[i-1][j] = xlutil.getCellData("sheet1", i, j);
			}
		}
		return logindata;
		
	}

}
