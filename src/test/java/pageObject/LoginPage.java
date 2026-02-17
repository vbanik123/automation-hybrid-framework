package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement userEmail;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement userPassword;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement submit;
	
	public void enterEmail(String email)
	{
		userEmail.clear();
		userEmail.sendKeys(email);
	}
	
	public void enterPassword(String password)
	{
		userPassword.sendKeys(password);
	}
	
	public void clickLogin()
	{
		submit.click();
	}

}
