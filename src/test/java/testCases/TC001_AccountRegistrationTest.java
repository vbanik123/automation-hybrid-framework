package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	    
    public static final String RESET = "\033[0m";   // Reset to default
    public static final String RED_BOLD = "\033[1;31m"; // Bold + Red
    public static final String GREEN_BOLD = "\033[1;32m"; // Bold + Green

	
	@Test(groups= {"Regression", "Master"})
	public void verify_account_registration() throws InterruptedException
	{
		logger.info("*************** Starting the TC001_AccountRegistrationTest ******************");
		try 
		{			
			HomePage hpage = new HomePage(driver);
			
			hpage.clickMyAccount();
			logger.info("Clicked on My Account Link");
			hpage.clickRegister();
			logger.info("Clicked on My Registere Link");
			
			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			logger.info("Providing customer details");
			regPage.enterFirstName(randomAlphaNumeric());
			regPage.enterLastName(randomAlphaNumeric());
			regPage.enterEmail(randomAlphaNumeric()+"@example.com");
			regPage.enterTelephone(randomNumber(10));
			regPage.enterPassWrd("test@123");
			regPage.enterConfmPassWrd("test@123");
			regPage.checkPolicy();
			regPage.clickContinue();
			String successMessage = regPage.getSuccessMessage();
			
			logger.info("Validating expected message");
			Assert.assertEquals(successMessage, "Your Account Has Been Created!");
			
			if(successMessage.equalsIgnoreCase("Your Account Has Been Created!"))
			{
				System.out.println(GREEN_BOLD + "✅ PASS: Registration successfully." + RESET);
			}
			else
			{
				System.out.println(RED_BOLD + "❌ FAILED: Registration Failed......." + RESET);
				logger.error("Test Case Failed........");
				logger.debug("Debug Logs");
				Assert.fail();
			}
			
		}
		catch(Exception e) {		
			
			e.printStackTrace();
			
		}
		logger.info("*************** Finished the TC001_AccountRegistrationTest ******************");
		
	}    

    


}
