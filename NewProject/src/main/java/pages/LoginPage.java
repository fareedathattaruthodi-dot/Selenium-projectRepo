package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	@FindBy(xpath="//input[contains(@name,'password')]") WebElement username;
	@FindBy(xpath="//input[contains(@name,'username')]") WebElement password;
	@FindBy(xpath="//button[text()='Sign In']") WebElement signIn;
	@FindBy(xpath="//b[text()='7rmart supermarket']") WebElement title;
	@FindBy(xpath="//p[text()='Admin Users']") WebElement adminuser;
	
	
	public LoginPage enterUserNameValue(String userNameValue) {
		username.sendKeys(userNameValue);
		return this;
		
		
	}
	public LoginPage enterPassWordValue(String passWordValue) {
		password.sendKeys(passWordValue);
		return this;
		
	}
	public HomePage clickSignInButton() {
		signIn.click();
		return new  HomePage(driver);
	}
	public boolean isadminEnablededButton() {
		return adminuser.isEnabled();
	}
	public boolean isTitleVisible() {
	 return	title.isDisplayed();
		
	}
	public String isButtonVisible() {
		return signIn.getText();
	}
}
