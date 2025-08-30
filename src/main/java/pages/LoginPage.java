package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	private By userNameTextBox = By.id("Email");
	private By passwordTextBox = By.id("Password");
	private By logIn = By.xpath("//button[text()=\"Log in\"]");
	
	// Constructor
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	// Methods for verification
	public void enterUserName(String userName) 
	{
		driver.findElement(userNameTextBox).clear();
		driver.findElement(userNameTextBox).sendKeys(userName);
	}
	
	public void enterPassword(String password) 
	{
		driver.findElement(passwordTextBox).clear();
		driver.findElement(passwordTextBox).sendKeys(password);
	}
	
	public void clickOnLoginButton() 
	{
		driver.findElement(logIn).click();
	}
	
	public void login(String userName, String password)
	{
		enterUserName(userName);
		enterPassword(password);
		clickOnLoginButton();
	}
	
}
