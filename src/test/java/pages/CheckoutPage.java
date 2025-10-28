package pages;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CheckoutPage {

	    WebDriver driver;

	    // Constructor
	    public CheckoutPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // First Name field
	    @FindBy(id = "first-name")
	    WebElement firstNameInput;

	    // Last Name field
	    @FindBy(id = "last-name")
	    WebElement lastNameInput;

	    // Postal/Zip Code field
	    @FindBy(id = "postal-code")
	    WebElement postalCodeInput;

	    // Continue button
	    @FindBy(id = "continue")
	    WebElement continueButton;

	    // Methods to interact with fields
	    public void enterFirstName(String firstName) {
	        firstNameInput.sendKeys(firstName);
	    }

	    public void enterLastName(String lastName) {
	        lastNameInput.sendKeys(lastName);
	    }

	    public void enterPostalCode(String postalCode) {
	        postalCodeInput.sendKeys(postalCode);
	    }

	    public void clickContinue() {
	        continueButton.click();
	    }
	}



