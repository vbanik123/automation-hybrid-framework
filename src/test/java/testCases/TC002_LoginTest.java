package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups= {"Sanity", "Master"})
	public void verify_login() throws InterruptedException
	{
		logger.info("************ Starting Test case TC002 Login Test ***************");
		
		try
		{
			// -- Home page to click on the My Account and Login link
			HomePage hp = new HomePage(driver);
			
			hp.clickMyAccount();
			hp.clickLogin();
			
			//---- Login Page
			LoginPage lp = new LoginPage(driver);
			
			lp.enterEmail(p.getProperty("email"));
			lp.enterPassword(p.getProperty("password"));
			lp.clickLogin();
			
			MyAccountPage  mAcPg = new MyAccountPage(driver);
			boolean target = mAcPg.isMyAccountPageExist();
			
			Assert.assertEquals(target, true,"Login Pass");
			//Assert.assertTrue(target);
			
			logger.info("************ Finished Test case TC002 Login Test ***************");
		}
		catch(Exception e)
		{
			logger.info("************ Finished Test case TC002 Login Test with exception ***************");
			e.printStackTrace();
			Assert.fail();
		}
		
	}

}
