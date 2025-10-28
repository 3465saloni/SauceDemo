package pages;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CheckoutOverviewPage {

	    WebDriver driver;

	    // Constructor
	    public CheckoutOverviewPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Example product in overview: Sauce Labs Backpack
	    @FindBy(xpath = "//*[text()='Sauce Labs Backpack']")
	    WebElement backpackInOverview;

	    // Example product in overview: Sauce Labs Bike Light
	    @FindBy(xpath = "//*[text()='Sauce Labs Bike Light']")
	    WebElement bikeLightInOverview;

	    // Finish button
	    @FindBy(id = "finish")
	    WebElement finishButton;

	    // Methods
	    public boolean isBackpackInOverview() {
	        return backpackInOverview.isDisplayed();
	    }

	    public boolean isBikeLightInOverview() {
	        return bikeLightInOverview.isDisplayed();
	    }

	    public void clickFinish() {
	        finishButton.click();
	    }
	}



