package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{
//constutor
	public RegistrationPage(WebDriver driver) {
		super(driver);
		
	}
//Locators
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txt_firstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txt_lastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txt_telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txt_confpassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chc_privacy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement clc_continue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement successmsg;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement clc_logout;
	
//Actions
	public void FirstName(String fname)
	{
		txt_firstname.sendKeys(fname);
	}
	public void LastName(String lname)
	{
		txt_lastname.sendKeys(lname);
	
	}
	public void Email(String email)
	{
		txt_email.sendKeys(email);
	}
	public void Telephone(String phone)
	{
		txt_telephone.sendKeys(phone);
	}
	public void Password(String password)
	{
		txt_password.sendKeys(password);
	}
	public void ConfPassword(String confpass)
	{
		txt_confpassword.sendKeys(confpass);
	}
	public void Privacy()
	{
		chc_privacy.click();
	}
    public void Continue()
    {
	    clc_continue.click();
    }
    public String SucessMsg()
    {
    	try
    	{
    		return(successmsg.getText());
    	}
    	catch(Exception e)
    	{
    		return (e.getMessage());
    	}
    }
    public void logout()
    {
    	clc_logout.click();
    }
	
	
	
	
	

}
