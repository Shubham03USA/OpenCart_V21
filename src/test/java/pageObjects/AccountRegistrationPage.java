package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.JavaScriptMethods;

public class AccountRegistrationPage extends BasePage
{  
	//Object Repository
	
	
	@FindBy(xpath = "//input[@id='input-firstname']") private WebElement txtfirstName ;
	@FindBy(xpath = "//input[@id='input-lastname']") private WebElement txtlastName;
	@FindBy(xpath = "//input[@id='input-email']") private WebElement txtemailId;
	@FindBy(xpath = "//input[@id='input-password']")  private WebElement txtpassWord;
	@FindBy(xpath = "//input[@class='form-check-input']") private WebElement subscribeBtn;
	@FindBy(xpath = "//input[@name='agree']") private WebElement privacyAndpolicyBtn;
	@FindBy(xpath = "//button[@class='btn btn-primary']") private WebElement continueBtn;
	
	@FindBy(xpath = "//h1[contains(text(),'Your Account Has Been Created!')]") private WebElement msgConfirmation;
	
	// constructor
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void setFirstName(String fName)
	{
		txtfirstName.sendKeys(fName);
	}

	public void setLastName(String lName)
	{
		txtlastName.sendKeys(lName);
	}
	public void setEmai(String email)
	{
		txtemailId.sendKeys(email);
	}
	
	public void setPassword(String pass)
	{
		txtpassWord.sendKeys(pass);
	}
	
	public void clickSubscribeBt() throws Throwable
	{
		JavaScriptMethods.waitForElement(driver, subscribeBtn);
		JavaScriptMethods.javascriptExecutorScrollDown(driver, subscribeBtn);
		JavaScriptMethods.javascriptExecutor(driver,subscribeBtn);
		//subscribeBtn.click();
		Thread.sleep(3000);
	}
	
	public void clickPrivacyAndpolicyBtn() throws Throwable
	{
		JavaScriptMethods.waitForElement(driver, privacyAndpolicyBtn);
		JavaScriptMethods.javascriptExecutorScrollDown(driver,privacyAndpolicyBtn);
		JavaScriptMethods.javascriptExecutor(driver,privacyAndpolicyBtn); // privacyAndpolicyBtn.click(); ==> click method not working
		Thread.sleep(3000);
		//privacyAndpolicyBtn.click();
	}
	
	public void clickContinueBtn() throws Throwable
	{
		//subscribeBtn.click();
		Thread.sleep(3000);
		JavaScriptMethods.javascriptExecutorScrollDown(driver,continueBtn);
		
	    //sol 1:
		continueBtn.click();
		
		//sol 2:
		//continueBtn.submit();
		
		//sol 3:
		//Actions act = new Actions(driver);
		//act.moveToElement(continueBtn).click().perform();
		
		//sol 4:
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].click();",continueBtn )
		
		//sol 5:
		//continueBtn.sendKeys(Keys.RETURN);
		
		//sol 6:
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	}
	
	public String getConfirmationmsg()
	{
		try 
		{
			return (msgConfirmation.getText());
		} 
		catch (Exception e) 
		{
			return (e.getMessage());
		}
	}
	
}
