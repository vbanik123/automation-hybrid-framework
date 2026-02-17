package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	// Define the characters you want to use in the random string
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();
    
    @BeforeClass(groups= {"Sanity","Regression", "Master"})
    @Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
    	try
    	{
    		//loading properties file
        	FileReader file=new FileReader(".//src//test//resources//config.properties");
        	p = new Properties();
        	p.load(file);
        	
        	logger = LogManager.getLogger(this.getClass());
        	
        	//------- Setting up for the remote execution through Selenium Grid -----
        	if(p.getProperty("execution_env").equalsIgnoreCase("remote")) 
        	{
        		DesiredCapabilities capabilities = new DesiredCapabilities();
        		
        		//OS
        		if(os.equalsIgnoreCase("windows"))
        		{
        			capabilities.setPlatform(Platform.WIN10);
        		}
        		else if (os.equalsIgnoreCase("mac"))
    			{
    				capabilities.setPlatform(Platform.MAC);
    			}
    			else
    			{
    				System.out.println("No matching os");
    				return;
    			}
        		
        		//browser
    			switch(br.toLowerCase())
    			{
	    			case "chrome": capabilities.setBrowserName("chrome"); break;
	    			case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
	    			default: System.out.println("No matching browser"); return;
    			}
    			
				URI uri = new URI("http://localhost:4444/wd/hub");
				//URL url = URL.of(uri, null);  // here the first argument is a URI, not a String
				//driver=new RemoteWebDriver(url,capabilities);
    			
        	}
        	
        	if(p.getProperty("execution_env").equalsIgnoreCase("local"))
    		{

    			switch(br.toLowerCase())
    			{
    			case "chrome" : driver=new ChromeDriver(); break;
    			case "edge" : driver=new EdgeDriver(); break;
    			case "firefox": driver=new FirefoxDriver(); break;
    			default: System.out.println("No matching browser.."); logger.error("No matching browser.. " + br);
    			return;
    			}
    		}        	
    		
    		driver.manage().deleteAllCookies();
    		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    		
    		//driver.get("https://tutorialsninja.com/demo/");
    		driver.get(p.getProperty("appURL")); // Reading URL from properties file.
    		driver.manage().window().maximize();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	
	}
	
	@AfterClass(groups= {"Sanity","Regression", "Master"})
	public void tearDown()
	{
		driver.quit();
	}
	
	public static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }
    
    public static String randomString(int len)
    {
    	String generatedString = RandomStringUtils.secure().nextAlphabetic(len);
    	return generatedString;
    }
    
    public static String randomNumber(int len)
    {
    	String generatedNumeric = RandomStringUtils.secure().nextNumeric(len);
    	return generatedNumeric;
    }
    
    public static String randomAlphaNumeric()
    {
    	String generatedString = randomString(5).toUpperCase();
    	String generatedNumeric = randomNumber(5);
    	return (generatedString + generatedNumeric);
    }
    
    public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}

}
