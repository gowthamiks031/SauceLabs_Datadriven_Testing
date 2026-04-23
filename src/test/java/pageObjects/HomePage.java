package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
WebDriver driver;

//constructor
public HomePage(WebDriver driver)
{
super(driver);
}

//Locators

@FindBy(xpath="//span[@class='title']")
WebElement confirmation;

@FindBy(xpath="//button[@id='react-burger-menu-btn']")
WebElement menuf;

@FindBy(xpath="//a[@id='logout_sidebar_link']")
WebElement logoutf;

//Action methods

public void menum()
{
	menuf.click();
	
}


public void logoutm()
{
	logoutf.click();
	
}
public boolean confirmationm()
{
    try {
        return confirmation.isDisplayed() && confirmation.getText().equals("Products");
    } catch (Exception e) {
        return false;
    }
}

}
