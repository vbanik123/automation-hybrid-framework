package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement myAccountHeader;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutLink;
	
	public boolean isMyAccountPageExist()
	{
		try
		{
			return(myAccountHeader.isDisplayed());
		}
		catch(Exception e)
		{
			//e.printStackTrace();
			return false;
		}
	}
	
	public void logoutApp()
	{
		logoutLink.click();
	}
	
	

}
