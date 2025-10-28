package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void verifyLoginTest() {
		LoginPage login = new LoginPage(driver);
		login.setUsername("standard_user");
		login.setPassword("secret_sauce");
		login.clickOnLogin();
		
		String expMsg = "Products";
		Assert.assertEquals(expMsg, "Products", " Login test failed!");
	}

}
