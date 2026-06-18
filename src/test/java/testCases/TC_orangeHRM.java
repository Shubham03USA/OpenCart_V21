package testCases;

import org.testng.annotations.Test;

import pageObjects.Demo_orangeHRM;
import testBase.BaseClass;

public class TC_orangeHRM extends BaseClass
{

	@Test(groups = {"Sanity","Master"})
	public void verifyLogin()
	{
		Demo_orangeHRM or = new Demo_orangeHRM(driver);
		or.verifyUsername(prop.getProperty("email"));
		or.verifyPass(prop.getProperty("password"));
		or.verifyloginbtn();
	}
}
