package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    //Const
	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	//Locators
	@FindBy(xpath="//a[@title='My Account']")
	WebElement clc_Account;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement clc_Register;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement clc_Login;
	
	//Actions
	
	public void Acct()
	{
		clc_Account.click();
	}
	public void Reg()
	{
		clc_Register.click();
	}
	public void Login()
	{
		clc_Login.click();
	}
	

}
