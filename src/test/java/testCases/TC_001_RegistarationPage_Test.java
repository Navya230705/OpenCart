package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTest;

public class TC_001_RegistarationPage_Test extends BaseTest{

	@Test(groups={"Regression","Master"})
	public void RegistarationData()
	{
		logger.info(" ***** Started TC_001_RegistarationPage Execution ****** ");
		try
		{

		HomePage hp =new HomePage(driver);
		hp.Acct();
		logger.info("Clicked on Account link");
		hp.Reg();
		logger.info("Clicked on Regesration link");
		RegistrationPage rp = new RegistrationPage(driver);	
		rp.FirstName(genarateAlpha());
		rp.LastName(genarateAlpha());
		rp.Email(genarateAlpha()+"@gmail.com");
		rp.Telephone(genarateNumeric());
		String pswrd = genarateAlphaNumeric();
		rp.Password(pswrd);
		rp.ConfPassword(pswrd);
		rp.Privacy();
		rp.Continue();
		logger.info("Capturing success Msg...");
		String smsg =rp.SucessMsg();
		Assert.assertEquals(smsg, "Your Account Has Been Created!");
		//Thread.sleep(5000);
		rp.logout();
	}
		catch(Exception e)
		{
			logger.error(" Test Failed ");
			//logger.debug("Debug logs...");
			Assert.fail();
		}
		
		logger.info("**** Finished TC_001_RegistarationPage Execution ******");
		
	}
	
	}


