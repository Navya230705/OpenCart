package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountsPage;
import testBase.BaseTest;

public class TC_002_LoginPage_Test extends BaseTest{
	@Test(groups= {"Sanity","Master"})
	public void LoginData()
	{
		
		//logger.info("****Tc_001_LoginPageTest Execution Started ****");
		try {
			//homepage
			//logger.info("****Entered into Homepage ****");
			
		    HomePage hp = new HomePage(driver);
		    
		    hp.Acct();
		    hp.Login();
		    
		    //login page
		  // logger.info("****Entering Login detiles ****");
		    LoginPage lp = new LoginPage(driver);
		   
		   // lp.Email(p.getProperty("email"));
		    lp.Email("navyadivya@gmail.com");
		   //lp.Password(p.getProperty("password"));
		    lp.Password("navya1234");
		    lp.Login();
		
		    //myacct page
		    MyAccountsPage map = new MyAccountsPage(driver);
		    boolean myaccmsg = map.MyAccountMsg();
		    //Assert.assertEquals(myaccmsg, true,"msg failed");
		    Assert.assertTrue(myaccmsg);
	}
		catch(Exception e)
		    {
			Assert.fail();
		    }
	
		//logger.info("****Tc_001_LoginPageTest Execution Finshed ****");

	}
	
}
