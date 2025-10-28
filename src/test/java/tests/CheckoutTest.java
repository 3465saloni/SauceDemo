package tests;
	import org.testng.annotations.Test;
	import base.BaseTest;
	import pages.LoginPage;
	import pages.ProductPage;
	import pages.CartPage;
	import pages.CheckoutPage;

	public class CheckoutTest extends BaseTest {

	    @Test
	    public void verifyCheckoutTest() {

	        // 1️⃣ Login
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
	        cart.clickCheckout(); // Click Checkout

	        // 5️⃣ CheckoutPage object
	        CheckoutPage checkout = new CheckoutPage(driver);

	        // 6️⃣ Fill user info
	        checkout.enterFirstName("John");
	        checkout.enterLastName("Doe");
	        checkout.enterPostalCode("12345");

	        // 7️⃣ Click Continue
	        checkout.clickContinue();
	    }
	}



