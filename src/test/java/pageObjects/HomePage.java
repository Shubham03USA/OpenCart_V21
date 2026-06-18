package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	// object repository
	
	@FindBy(xpath = "//span[contains(text(),'My Account')]") private WebElement linkMyAccountbtn;
	@FindBy(xpath = "//a[contains(text(),'Register')]")  private WebElement linkRegister;
	@FindBy(xpath = "//a[contains(text(),'Login')]") private WebElement btnLogin;
	
	// constructor
	
	public HomePage(WebDriver driver) 
	{
		super(driver);
	}
	
	public void clickMyAccount()
	{
		
		linkMyAccountbtn.click();
	}
	
	public void clickRegister()
	{
		linkRegister.click();
	}
	
	public void clickLoginBtn()
	{
		btnLogin.click();
	}
	
}
