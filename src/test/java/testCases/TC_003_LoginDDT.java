package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountsPage;
import testBase.BaseTest;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseTest {
	
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="DataDriven")
	public void verify_loginddt(String email,String password,String expected)
	{
		logger.info("*****TC_003_LoginDDT Started*****");
		try {
		logger.info("****Entered into Homepage ****");
	    HomePage hp = new HomePage(driver);
	    hp.Acct();
	    hp.Login();
	    logger.info("****Entering Login detiles ****");
	    LoginPage lp = new LoginPage(driver);
	    lp.Email(email);
	    lp.Password(password);
	    lp.Login();
	
	    MyAccountsPage map = new MyAccountsPage(driver);
	    boolean myaccmsg = map.MyAccountMsg();
	    //Data valid - login sucess-test pass
	     //            - login unsucess - testfail
	    //Data Invalid - login Unsucess - test pass
	    //            - login sucess- test fail
	    
	    if(expected.equalsIgnoreCase("Valid"))
	    {
	    	if(myaccmsg==true)
	    	{
	    		map.Logout();
	    		Assert.assertTrue(true);
	    	}
	    	else
	    	{
	    		Assert.assertTrue(false);
	    	}
	    }
	    if(expected.equalsIgnoreCase("Invalid"))
	    {
	    	if(myaccmsg==true)
	    	{
	    		map.Logout();
	    		Assert.assertTrue(false);
	    	}
	    	else
	    	{
	    		Assert.assertTrue(true);
	    	}
	    }
	    
	}
		catch(Exception e)
		{
			Assert.fail();
		}
logger.info("****Finished TC_003_LoginDDT*****");
}
}
