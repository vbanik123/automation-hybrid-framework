package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	WebDriver driver;
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement firstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement confmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement policy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement continueButtn;
	
	@FindBy(xpath="//div[@id='content']/h1")
	WebElement successMsg;
	
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement successContinueButtn;
	
	public void enterFirstName(String fName)
	{
		firstName.sendKeys(fName);
	}
	
	public void enterLastName(String lName)
	{
		lastName.sendKeys(lName);
	}
	
	public void enterEmail(String emailAdd)
	{
		System.out.println("Email Address : " + emailAdd);
		email.sendKeys(emailAdd);
	}
	
	public void enterTelephone(String telNum)
	{
		telephone.sendKeys(telNum);
	}
	
	public void enterPassWrd(String paSSwOrd)
	{
		password.sendKeys(paSSwOrd);
	}
	
	public void enterConfmPassWrd(String cnfPaSSword)
	{
		confmPassword.sendKeys(cnfPaSSword);
	}
	
	public void checkPolicy()
	{
		policy.click();
	}
	
	public void clickContinue()
	{
		continueButtn.click();
	}
	
	public String getSuccessMessage()
	{
		try
		{
			return successMsg.getText();
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
		
	}

}
