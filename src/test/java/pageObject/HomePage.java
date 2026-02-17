package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement myAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement registartion;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement login;
	
	public void clickMyAccount()
	{
		myAccount.click();
	}
	
	public void clickRegister() throws InterruptedException
	{
		Thread.sleep(3000);
		registartion.click();
	}
	
	public void clickLogin() throws InterruptedException
	{
		Thread.sleep(3000);
		login.click();
	}

}
