package pages;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class ProductPage {

	    WebDriver driver;

	    // Constructor
	    public ProductPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Example Product: Sauce Labs Backpack
	    @FindBy(id = "add-to-cart-sauce-labs-backpack")
	    WebElement addBackpackToCartBtn;

	    // Example Product: Sauce Labs Bike Light
	    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
	    WebElement addBikeLightToCartBtn;

	    // Cart button (top right)
	    @FindBy(className = "shopping_cart_link")
	    WebElement cartButton;

	    // Methods to interact with products
	    public void addBackpackToCart() {
	        addBackpackToCartBtn.click();
	    }

	    public void addBikeLightToCart() {
	        addBikeLightToCartBtn.click();
	    }

	    public void clickOnCart() {
	        cartButton.click();
	    }
	}



