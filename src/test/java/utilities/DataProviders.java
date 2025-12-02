package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//Dataprovider1
	@DataProvider(name="LoginData")
	public String [] [] getData() throws IOException
	{
		String path=".//testData//OpenCarrt_LoginData.xlsx";//taking xl file from testdata
		ExcellUtility xlutill= new ExcellUtility(path);//creating an object for xlutillity
		int totalrows=xlutill.getRowCount("sheet1");
		int totalcols=xlutill.getCellCount("sheet1", 1);
		String logindata [][]= new String[totalrows][totalcols];//created for two dimension arry which can store data
		for(int i=1;i<=totalrows;i++)//1 read the data from xl storing in two dimensional array
		{
			for(int j=0;j<totalcols;j++)//0 i is row j is col
			{
				logindata[i-1][j]=xlutill.getCellData("Sheet1", i, j);//1,0
			}
		}
		return logindata;//returing two dimensional arry
		
	}
}
