package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC002_LoginTTD extends BaseClass{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups= "datadriven")//getting data from different class
	
	public void Verify_loginTTD(String username, String password, String exp)
	{
		driver.navigate().refresh(); 
		logger.info("***TC002_LoginTTD execution started...***");
		
		try {
		//LoginPage
	LoginPage lp=new LoginPage(driver);
	lp.usernamem(username);
	lp.passwordm(password);
	lp.loginm();
	
	//HomePage
	HomePage hp=new HomePage(driver);
	boolean confmsg=hp.confirmationm();
	
	
	if(exp.equalsIgnoreCase("valid"))
	{
		if(confmsg==true)
		{
			hp.menum();
			hp.logoutm();
			Assert.assertTrue(true);
			
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	
	
	else if(exp.equalsIgnoreCase("invalid"))
	{
		if(confmsg==true)
		{
			hp.menum();   
			hp.logoutm();
			Assert.assertTrue(false);
			
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
		}catch(Exception e)
		{
			 e.printStackTrace();  // show real error
			    Assert.fail(e.getMessage());
		}
		logger.info("***TC002_LoginTTD execution finished...***");
		
}
}