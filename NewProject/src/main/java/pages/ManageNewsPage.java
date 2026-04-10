package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	WebDriver driver;
	ManageNewsPage( WebDriver driver){
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	@FindBy(xpath="//a[text()=' New']") WebElement newOfNewsPage;
	@FindBy(xpath="//textarea[@id='news']") WebElement newsTextArea;
	@FindBy(xpath="//button[text()='Save']") WebElement saveButton;
	@FindBy(xpath="//a[text()=' Search']") WebElement searchButton;
	@FindBy(xpath="//input[@name='un']") WebElement searchBox;
	@FindBy(xpath="//button[@name='Search']") WebElement fianlSearchButton;
	
	public ManageNewsPage clickNewButton() {
		newOfNewsPage.click();
		return this;
	}
	public ManageNewsPage enterNews(String news) {
		newsTextArea.sendKeys(news);
		return this;
		}
	public ManageNewsPage clickSaveNewsButton() {
		saveButton.click();
		return this;
		}
	public boolean isTextAreaVisible() {
		return newsTextArea.isDisplayed();
	}
	
}
