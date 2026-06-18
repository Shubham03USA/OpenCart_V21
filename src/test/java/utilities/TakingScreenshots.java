package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import testBase.BaseClass;

public class TakingScreenshots extends BaseClass
{ 
	
	public static String captureScreen(String tname)
	{
		String dateTime = new SimpleDateFormat("dd-MM-YYYY-hh-mm-ss").format(new Date());
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		String trgpath ="D:\\OpenCart_V21\\OpenCart_V21\\src\\test\\resources\\screenshots\\"+tname+"-"+dateTime+".png";
		//String trgpath = System.getProperty("user.dir")+"\\screenshots\\"+tname+"--"+dateTime;
		
		File trg = new File(trgpath);
		
		src.renameTo(trg);
		return trgpath;
		
	}

}
 
/*
         //static WebDriver driver;
            public static String getDate()
            {
	            return new SimpleDateFormat("dd-MM-YYYY -- hh-mm-ss").format(new Date());		
            }

            public static void takeScreenshot(String nameofMethod) throws IOException
            {
	            TakesScreenshot ts = (TakesScreenshot) driver;
	            File src = ts.getScreenshotAs(OutputType.FILE);
	            File trg = new File("D:\\Macys-Ecom\\com.macys\\src\\test\\resources\\screenshots\\"+nameofMethod+"--"+getDate()+".png");
               // FileHandler.copy(src, trg);
                FileUtils.copyFile(src, trg);	    
            }
*/