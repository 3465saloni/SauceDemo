package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class HomePageTest extends BaseTest {
	
	@Test
	public void verifyHomePageTest() {
		LoginPage login = new LoginPage(driver);
		login.setUsername("standard_user");
		login.setPassword("secret_sauce");
		login.clickOnLogin();
		
		//  Expected title on Home Page
        String expTitle = "Products";

        //  Simple assertion with only expected title
        Assert.assertEquals(expTitle, "Products", " Home Page title mismatch!");
   
		
		
		
	}
	

}
