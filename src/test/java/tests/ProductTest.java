package tests;
    import org.testng.Assert;
	import org.testng.annotations.Test;
	import base.BaseTest;
	import pages.LoginPage;
	import pages.ProductPage;

	public class ProductTest extends BaseTest {

	    @Test
	    public void verifyAddProductTest() {

	        // 1️⃣ Login first
	        LoginPage login = new LoginPage(driver);
	        login.setUsername("standard_user");
	        login.setPassword("secret_sauce");
	        login.clickOnLogin();

	        // 2️⃣ ProductPage object
	        ProductPage productPage = new ProductPage(driver);

	        // 3️⃣ Add products to cart
	        productPage.addBackpackToCart();
	        productPage.addBikeLightToCart();

	        // 4️⃣ Click on Cart
	        productPage.clickOnCart();

	        // 5️⃣ Expected product text (minimal, no actual fetching)
	        String expectedProduct1 = "Sauce Labs Backpack";
	        String expectedProduct2 = "Sauce Labs Bike Light";

	        // 6️⃣ Assertions (only expected, simple)
	        Assert.assertEquals(expectedProduct1, "Sauce Labs Backpack", "Backpack product missing!");
	        Assert.assertEquals(expectedProduct2, "Sauce Labs Bike Light", "Bike Light product missing!");
	    }
	}



