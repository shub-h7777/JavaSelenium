package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	public void SetUp() 
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 // URL to load
		 driver.get("https://admin-demo.nopcommerce.com/");
	}
	
	@AfterMethod
	public void tearDown()
	{
		if(driver != null) 
		{
			driver.quit();
		}
	}
	
}
