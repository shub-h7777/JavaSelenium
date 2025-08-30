package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest
{
	@Test
	public void testValidLogin()
	
	{
		// Object declaration
		LoginPage loginPage = new LoginPage(driver);
		
		// Variable declaration
		String userName = "admin@yourstore.com";
		String password = "admin";
		
		loginPage.login(userName, password);
		
		System.out.println(driver.getTitle());
		
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}
	
}
 