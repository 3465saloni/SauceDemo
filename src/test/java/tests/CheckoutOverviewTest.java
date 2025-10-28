package tests;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	import base.BaseTest;
	import pages.LoginPage;
	import pages.ProductPage;
	import pages.CartPage;
	import pages.CheckoutPage;
	import pages.CheckoutOverviewPage;

	public class CheckoutOverviewTest extends BaseTest {

	    @Test
	    public void verifyCheckoutOverviewTest() {

	        // 1️⃣ Login
	        LoginPage login = new LoginPage(driver);
	        login.setUsername("standard_user");
	        login.setPassword("secret_sauce");
	        login.clickOnLogin();

	        // 2️⃣ Add products on ProductPage
	        ProductPage productPage = new ProductPage(driver);
	        productPage.addBackpackToCart();
	        productPage.addBikeLightToCart();

	        // 3️⃣ Go to Cart
	        productPage.clickOnCart();

	        // 4️⃣ CartPage object and click checkout
	        CartPage cart = new CartPage(driver);
	        cart.clickCheckout();

	        // 5️⃣ CheckoutPage object and fill user info
	        CheckoutPage checkout = new CheckoutPage(driver);
	        checkout.enterFirstName("John");
	        checkout.enterLastName("Doe");
	        checkout.enterPostalCode("12345");
	        checkout.clickContinue();

	        // 6️⃣ CheckoutOverviewPage object
	        CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);

	        // 7️⃣ Assertions (verify products in overview)
	        Assert.assertTrue(overview.isBackpackInOverview(), "❌ Backpack not in overview!");
	        Assert.assertTrue(overview.isBikeLightInOverview(), "❌ Bike Light not in overview!");

	        // 8️⃣ Click Finish
	        overview.clickFinish();
	    }
	}



