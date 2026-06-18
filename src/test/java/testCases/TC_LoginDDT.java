package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;


public class TC_LoginDDT extends BaseClass
{
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups = "DataDriven")
	public void verify_LoginDDT(String email, String pass, String exp) throws Throwable
	{
		try 
		{
			logger.info("-------- Start login Test with DDT -----");

			// Home page
			HomePage hp = new HomePage(driver);
			
			hp.clickMyAccount();
			logger.info("Clicked on My Account Link");
			
			hp.clickLoginBtn();
			logger.info("Clicked on Login Link");

			// Login
			LoginPage lp = new LoginPage(driver);
			
			lp.setEmail(email);
			logger.info("Entered email address from Excel file...");

			lp.setPassword(pass);
			logger.info("Entered Password from Excel file...");
			
			lp.clickLogin();
			logger.info("Clicked on Login Button...");

			// MyAccount page
			MyAccountPage mp = new MyAccountPage(driver);
			boolean trg_page = mp.isMyAccountExist();
			logger.info("Login Successfull and Landed on My Account Page...");

			// Data is valid = login success -> test pass -> logout
			// login fail -> test fail

			// Data is invalid = login success -> test fail -> logout
			// login fail -> test pass

			if (exp.equalsIgnoreCase("Valid")) 
			{
				if (trg_page == true) 
				{
					System.out.println("Login Is SuccesFull");
					mp.clickLogout();
					logger.info("Clicked on Logout Button...");
					Assert.assertTrue(true);

				} 
				else 
				{
					System.out.println("Login Is Not SuccesFull");
					Assert.assertTrue(false);
				}
			}

			if (exp.equalsIgnoreCase("Invalid")) 
			{
				if (trg_page == true) 
				{
					System.out.println("Login Is Not SuccesFull");
					mp.clickLogout();
					Assert.assertTrue(false);
				} 
				else 
				{
					System.out.println("Login Is SuccesFull");
					Assert.assertTrue(true);
				}
			}

			logger.info("-------- Finish login Test with DDT -----");
		}
		catch (Exception e) 
		{
			Assert.assertTrue(false);
		}
}
}
