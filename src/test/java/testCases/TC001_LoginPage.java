package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_LoginPage extends BaseClass {
	
	@Test(groups= {"Sanity","Master"})
	public void verifyLoginPage()
	{
		
		logger.info("Starting of TC001_LoginPage");
	LoginPage lp=new LoginPage(driver);
	
	
	lp.usernamem("standard_user");
	logger.info("Entered username"); 
	
	
	lp.passwordm("secret_sauce");
	logger.info("Entered password");
	
	
	lp.loginm();
	logger.info("Clicked on login button");
	
	}
}
