package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage {

    WebDriver driver;

    // Constructor
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Thank You message
    @FindBy(xpath = "//*[contains(text(),'THANK YOU FOR YOUR ORDER')]")
    public WebElement thankYouMessage;
    
    // Method to check if message is displayed
    public boolean isThankYouMessageDisplayed() {
        return thankYouMessage.isDisplayed();
    }
}
