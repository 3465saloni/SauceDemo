package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;

public class CheckoutCompleteTest extends BaseTest {

    @Test
    public void verifyCheckoutCompleteTest() {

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

        // 4️⃣ CartPage object and click checkout
        CartPage cart = new CartPage(driver);
        cart.clickCheckout();

        // 5️⃣ CheckoutPage object and fill user info
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterFirstName("John");
        checkout.enterLastName("Doe");
        checkout.enterPostalCode("12345");
        checkout.clickContinue();

        // 6️⃣ CheckoutOverviewPage object and click finish
        CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);
        overview.clickFinish();

     // 6️⃣ Initialize CheckoutCompletePage
        CheckoutCompletePage complete = new CheckoutCompletePage(driver);

        // 7️⃣ Explicit Wait for Thank You message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(complete.thankYouMessage));

        // 8️⃣ Assertion
        Assert.assertTrue(complete.isThankYouMessageDisplayed(), "❌ Thank You message not displayed!");
    }
}