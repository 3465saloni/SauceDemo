package tests;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	import base.BaseTest;
	import pages.LoginPage;
	import pages.ProductPage;
	import pages.CartPage;

	public class CartTest extends BaseTest {

	    @Test
	    public void verifyCartTest() {

	        // 1️⃣ Login first
	        LoginPage login = new LoginPage(driver);
	        login.setUsername("standard_user");
	        login.setPassword("secret_sauce");
	        login.clickOnLogin();

	        // 2️⃣ Add products on ProductListPage
	        ProductPage productPage = new ProductPage(driver);
	        productPage.addBackpackToCart();
	        productPage.addBikeLightToCart();

	        // 3️⃣ Go to Cart
	        productPage.clickOnCart();

	        // 4️⃣ CartPage object
	        CartPage cart = new CartPage(driver);

	        // 5️⃣ Simple assertions (expected products)
	        Assert.assertTrue(cart.isBackpackInCart(), "❌ Backpack not in cart!");
	        Assert.assertTrue(cart.isBikeLightInCart(), "❌ Bike Light not in cart!");

	        // 6️⃣ Click Checkout
	        cart.clickCheckout();
	    }
	}



