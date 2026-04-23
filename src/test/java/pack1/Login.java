package pack1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {
	
	
	
	@Test
	public void productlist()
	{
	
	WebDriver driver=new ChromeDriver();	
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
	driver.findElement(By.xpath("(//input[@id='password'])[1]")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("(//input[@id='login-button'])[1]")).click();
	
	List<WebElement> prodlist=driver.findElements(By.xpath("//div[@class='inventory_item_name ']"));
	int products=prodlist.size();
	System.out.println("No of products : "+products);
	
	Boolean status1=driver.findElement(By.xpath("//img[@alt='Sauce Labs Backpack']")).isDisplayed();
	System.out.println(status1);
	
	Boolean status2=driver.findElement(By.xpath("//img[@alt='Sauce Labs Fleece Jacket']")).isDisplayed();
	System.out.println(status2);
	
	
	}
}
