package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
//construtor
	public LoginPage(WebDriver driver) {
		super(driver);	
	}
//Locators
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement clc_login;
	
//Actions
	public void Email(String email)
	{
		txt_email.sendKeys(email);
	}
	public void Password(String paswd)
	{
		txt_password.sendKeys(paswd);
	}
	public void Login()
	{
		clc_login.click();
	}

}
