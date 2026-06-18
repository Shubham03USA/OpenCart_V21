package testBase;

import java.io.FileReader;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass 
{
public static WebDriver driver;
public Logger logger; //log4j
public Properties prop;
	
	@BeforeClass(groups = {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws Throwable
	{
		// Loading properties file
		
		String config_path = "D:\\OpenCart_V21\\OpenCart_V21\\src\\test\\resources\\config.properties";
		
		FileReader file = new FileReader(config_path);
		prop = new Properties();
		prop.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		//===================================== Grid code Start from here ==================================

		if (prop.getProperty("execution_env").equalsIgnoreCase("remote")) 
		{
			//String huburl = "http://localhost:4444/wd/hub";
			
			DesiredCapabilities cap = new DesiredCapabilities();

			// OS

			if (os.equalsIgnoreCase("windows")) 
			{
				cap.setPlatform(Platform.WIN10);
			} 
			else if (os.equalsIgnoreCase("linux")) 
			{
				cap.setPlatform(Platform.LINUX);
			}
			else if (os.equalsIgnoreCase("mac")) 
			{
				cap.setPlatform(Platform.MAC);
			} 
			else 
			{
				System.out.println("No Matching OS..");
				return;
			}

			// browser

			switch (br.toLowerCase()) 
			{
			case "chrome":
				cap.setBrowserName("chrome");
				break;
			case "edge":
				cap.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				cap.setBrowserName("firefox");
				break;

			default:
				System.out.println("Illegal Browser input...");
				return;
			}

			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);

		}

//================================ Grid code ends here ===================================================
		
		if (prop.getProperty("execution_env").equalsIgnoreCase("local")) 
		{
			switch (br.toLowerCase()) 
			{
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;

			default:
				System.out.println("Illegal Browser input...");
				return;
			}
		}	
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("appUrl1"));
		driver.manage().window().maximize();
	 
	}
	
	public String randomString()
	{
		String randString =  RandomStringUtils.randomAlphabetic(5);
		return randString;
	}
		
	public String randomNumber()
	{
		String randNumber =  RandomStringUtils.randomNumeric(10);
		return randNumber;
	}
	
	public String randomAlphaNumber()
	{
		String randString =  RandomStringUtils.randomAlphabetic(3);
		String randNumber =  RandomStringUtils.randomNumeric(3);

		return (randNumber+"@*"+randString);
	}
		
	@AfterClass(groups = {"Sanity","Regression","Master"})
	public void teardown()
	{
		driver.close();
	}
}
