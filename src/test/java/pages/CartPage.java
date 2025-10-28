package pages;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CartPage {

	    WebDriver driver;

	    // Constructor
	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Example product in cart: Sauce Labs Backpack
	    @FindBy(xpath = "//*[text()='Sauce Labs Backpack']")
	    WebElement backpackInCart;

	    // Example product in cart: Sauce Labs Bike Light
	    @FindBy(xpath = "//*[text()='Sauce Labs Bike Light']")
	    WebElement bikeLightInCart;

	    // Checkout button
	    @FindBy(id = "checkout")
	    WebElement checkoutButton;

	    // Methods
	    public boolean isBackpackInCart() {
	        return backpackInCart.isDisplayed();
	    }

	    public boolean isBikeLightInCart() {
	        return bikeLightInCart.isDisplayed();
	    }

	    public void clickCheckout() {
	        checkoutButton.click();
	    }
	}



