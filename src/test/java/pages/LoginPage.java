package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// ================= Locators ========================
	@FindBy(xpath = "//*[@id = 'user-name']")
	WebElement userName;
	
	@FindBy(xpath = "//*[@id = 'password']")
	WebElement password;
	
	@FindBy(xpath = "//*[@id = 'login-button']")
	WebElement loginBtn;
	
	
	// =================== Actions =======================
	
	public void setUsername(String user) {
		userName.sendKeys(user);
	}
	
	public void setPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void clickOnLogin() {
		loginBtn.click();
	}
}
