package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	
	@FindBy(xpath = "//input[@id='input-email']") private WebElement txtEmailAddress;
	@FindBy(xpath = "//input[@id='input-password']") private WebElement txtPassword;
	@FindBy(xpath = "//button[contains(text(),'Login')]") private WebElement btnLogin;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void setEmail(String email) throws Throwable
	{
		Thread.sleep(2000);
		txtEmailAddress.sendKeys(email);
	}

	public void setPassword(String pass) throws Throwable
	{
		Thread.sleep(2000);
		txtPassword.sendKeys(pass);
	}
	
	public void clickLogin() throws Throwable
	{
		btnLogin.click();
		Thread.sleep(5000);
	}
	
}
