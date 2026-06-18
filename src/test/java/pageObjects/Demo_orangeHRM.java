package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Demo_orangeHRM extends BasePage
{

	public Demo_orangeHRM(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath = "//input[@placeholder='Username']")WebElement username;
	@FindBy(xpath = "//input[@placeholder='Password']")WebElement password;
	@FindBy(xpath = "//button[@type='submit']") WebElement btnlogin;
	
	public void verifyUsername(String name)
	{
		username.sendKeys(name);
	}
	
	public void verifyPass(String pass)
	{
		password.sendKeys(pass);
	}
	
	public void verifyloginbtn()
	{
		btnlogin.click();
	}
	

}
