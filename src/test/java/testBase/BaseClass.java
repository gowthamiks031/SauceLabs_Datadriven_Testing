package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseClass {
public WebDriver driver;
public Logger logger;
public Properties p;
	
	@BeforeClass(groups= {"sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
		  
		    ChromeOptions options = new ChromeOptions();

		    Map<String, Object> prefs = new HashMap<>();

		    // Disable password save popup
		    prefs.put("credentials_enable_service", false);
		    prefs.put("profile.password_manager_enabled", false);

		    // Disable password leak detection (THIS is your issue)
		    prefs.put("profile.password_manager_leak_detection", false);

		    options.setExperimentalOption("prefs", prefs);

		    options.addArguments("--disable-notifications");

		  
		//loading config.properties file
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
		case "chrome":driver = new ChromeDriver(options);break;
		case "edge":driver = new EdgeDriver();break;
		case "firefox":driver = new FirefoxDriver();break;
		default: System.out.println("Invalid browser name..");return;
		}
		
		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));//reading URL from properties file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"sanity","Regression","Master"})
	public void teardown()
	{
	driver.quit();	
	}

}
