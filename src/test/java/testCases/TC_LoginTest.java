package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_LoginTest extends BaseClass
{
	@Test(groups = {"Sanity","Master"})
	public void verify_Login() throws Throwable
	{
		logger.info("-------Starting TC_LoginTest ---");
		
		try
		{
			
			HomePage hp = new HomePage(driver);
			
			hp.clickMyAccount();
			logger.info("Clicked on My Account Link");
			
			hp.clickLoginBtn();
			logger.info("Clicked on Login Link");

			// Login Page

			LoginPage lp = new LoginPage(driver);
			
			lp.setEmail(prop.getProperty("email"));
			logger.info("Entered email address from config file...");
			
			lp.setPassword(prop.getProperty("password"));
			logger.info("Entered Password from config file...");
			
			lp.clickLogin();
			logger.info("Clicked on Login Button...");


			// My Account Page

			MyAccountPage mp = new MyAccountPage(driver);

			boolean trg_page = mp.isMyAccountExist();
			logger.info("Login Successfull and Landed on My Account Page...");

			Assert.assertEquals(trg_page, true, "Login Failed");
			
			mp.clickLogout();
			logger.info("Clicked on Logout Button...");


			//Assert.assertTrue(trg_page);
		}
		catch (Exception e) 
		{
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
		
		logger.info("--- Endding TC_LoginTest ---");
	}
	
}
