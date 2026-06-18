package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.JavaScriptMethods;

public class MyAccountPage extends BasePage
{

	public MyAccountPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath = "//h1[contains(text(),'My Account')]") private WebElement msgHeading;
	//@FindBy(xpath = "//a[@class='list-group-item'][contains(text(),'Logout')]") private WebElement btnLogout;
    @FindBy(xpath = "//div[@class='list-group mb-3']//a[text()='Logout']")private WebElement btnLogout;
	
	public boolean isMyAccountExist()
	{
		try
		{
			return msgHeading.isDisplayed();
		}
		catch (Exception e) 
		{
			return false;
		}
	}
	
	public void clickLogout()
	{
		JavaScriptMethods.javascriptExecutorScrollDown(driver, btnLogout);
		btnLogout.click();
	}
	

}
