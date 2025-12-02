package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountsPage extends BasePage{

	public MyAccountsPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement myacc;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement clc_logout;
	
	
	
	public boolean MyAccountMsg()
	{
		try
		{
		return (myacc.isDisplayed());
	}
	
	catch(Exception e)
	{
		return false;
	}
	}
	public void Logout()
	{
		clc_logout.click();
	}
}
	


