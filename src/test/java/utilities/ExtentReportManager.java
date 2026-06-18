package utilities;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener
{
	public ExtentReports report; // add common info on the report
	public ExtentSparkReporter spark; // for UI of the report
	public ExtentTest test; // create test case entries in the report and update the status of the methods
	
	String reportName;
	
	@Override
	public void onStart(ITestContext context) 
	{
		// UI Setting
		String timeStamp  = new SimpleDateFormat("dd-MM-YYYY_hh-mm-ss").format(new Date());
		
		reportName = "Test-report_" + timeStamp + ".html";	
		spark = new ExtentSparkReporter("D:\\OpenCart_V21\\OpenCart_V21\\src\\test\\resources\\extentReports\\"+ reportName);
		
		spark.config().setDocumentTitle("Automation Testing"); // title of the report
		spark.config().setReportName("Functional Testing"); // name of the report
		spark.config().setTheme(Theme.STANDARD);		
		
		//System info 
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Application Name", "OpenCart");
		report.setSystemInfo("User name", System.getProperty("user.name"));
		report.setSystemInfo("Environment", "QA");
		//report.setSystemInfo("Computer Name", "LocalHost");
		//report.setSystemInfo("OS", "Windows");
		//report.setSystemInfo("BrowserName", "Chrome");
				
		// these value are dynamically fetch at runtime from xml 
		
		String os = context.getCurrentXmlTest().getParameter("os"); // these os value mentioned in xml
		report.setSystemInfo("Operating system", os);
		
		String browser = context.getCurrentXmlTest().getParameter("browser"); // these browser value mentioned in xml
		report.setSystemInfo("browser", browser);
		
		List<String> includegrp = context.getCurrentXmlTest().getExcludedGroups();// these will show which group will running 
		
		if(!includegrp.isEmpty()) // if there is group not present then only print available value in report
		{
			report.setSystemInfo("Groups", includegrp.toString());
		}
	
	}
	
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		test = report.createTest(result.getTestClass().getName()); // create new entry in the report and add name of the class
		test.assignCategory(result.getMethod().getGroups()); // it will display group in report
		test.log(Status.PASS,result.getName()+ " - Successfully Executed.."); // Update the result pass 
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		test = report.createTest(result.getTestClass().getName()); // create new entry in the report and add name of the class
		test.assignCategory(result.getMethod().getGroups()); // it will display group in report
		
		test.log(Status.FAIL,result.getName()+" - failed"); // Update the result fail 
		test.log(Status.INFO,result.getThrowable()); // give error msg on console in report
	
		// this will attache screenshot to report
		try 
		{
			String imglocation = TakingScreenshots.captureScreen(result.getName());
			test.addScreenCaptureFromPath(imglocation);
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		/* it just trigger not attach to report old code 
		try {
			TakingScreenshots.takeScreenshot(result.getName());
		} catch (IOException e) {
			e.printStackTrace();
		}*/
		
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		test = report.createTest(result.getName()); // create new entry in the report
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP,result.getName()+ " - Test case Skipped"); // Update the result skipped
		test.log(Status.INFO,result.getThrowable()); // give error msg on console
	}
	
	
	@Override
	public void onFinish(ITestContext context)
	{
		report.flush(); // this will store all information in the report at last on finish method
		
		 // if you want to open report file automatically then use this code ===> Optional 
		
		String pathofReport = "D:\\OpenCart_V21\\OpenCart_V21\\src\\test\\resources\\extentReports\\"+reportName;
		//String pathofReport = System.getProperty("user.dir")+"\\extentReports\\"+reportName;
		File exrepot = new File(pathofReport);
		
		try 
		{
			Desktop.getDesktop().browse(exrepot.toURI()); // this will open report
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
