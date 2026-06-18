package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_AccountRegistration extends BaseClass
{
	
	@Test(groups = {"Regression","Master"})
	public void verify_account_registeration() throws Throwable
	{
		logger.info(" ---- Starting Account Registration Test ----- ");
		
		try 
		{
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked on My Account Link");
			hp.clickRegister();
			logger.info("Clicked on Registration Link");

			AccountRegistrationPage arp = new AccountRegistrationPage(driver);
			arp.setFirstName(randomString().toUpperCase());
			logger.info("User Name Entered...");
			arp.setLastName(randomString().toUpperCase());
			logger.info("User Last Name Entered...");
			arp.setEmai(randomString() + "d@gmail.com");
			logger.info("Email address Entered...");
			arp.setPassword(randomAlphaNumber());
			logger.info("Password Entered...");

			arp.clickSubscribeBt();
			logger.info("Clicked on Subscribe button..");
			arp.clickPrivacyAndpolicyBtn();
			logger.info("Clicked on privacy Policy button...");
			arp.clickContinueBtn();
			logger.info("Clicked on Contineu button...");

			String msg = arp.getConfirmationmsg();
			if(msg.equalsIgnoreCase("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test Failed..");
				logger.debug("Debug logs..");
				Assert.assertTrue(false);
			}
			//Assert.assertEquals(msg, "Your Account Has Been Created!");
		}
		catch (Exception e) 
		{
			Assert.fail();
		}
		
		logger.info(" ---- Finished Account Registration Test ----- ");
	}
	
	
}
