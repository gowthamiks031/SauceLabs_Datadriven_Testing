package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
WebDriver driver;

//constructor
public LoginPage(WebDriver driver)
{
super(driver);
}

//Locators
@FindBy(xpath="//input[@id='user-name']")
WebElement usernamef;

@FindBy(xpath="//input[@id='password']")
WebElement passwordf;

@FindBy(xpath="//input[@id='login-button']")
WebElement loginbtn;



public void usernamem(String username)
{
	 usernamef.clear(); 
	usernamef.sendKeys(username);
}

public void passwordm(String password)
{  
	passwordf.clear(); 
	passwordf.sendKeys(password);
}

public void loginm()
{
	loginbtn.click();
}



}
