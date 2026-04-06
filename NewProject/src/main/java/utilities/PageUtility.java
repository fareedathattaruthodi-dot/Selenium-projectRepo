package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class PageUtility {
	public void selectByVisibleText(WebElement element, String visibletext) {
		Select select = new Select(element);
		select.selectByVisibleText(visibletext);
	}
public void selectByIndex(WebElement element,Integer index) {
	 Select select=new Select(element);
	 select.selectByIndex(index);
	
}
public void selectByValue(WebElement element,String value) {
	Select select =new Select(element);
	select.selectByValue(value);
}
public void rightClick(WebDriver driver,WebElement element) {
	Actions actions=new Actions(driver);
	actions.contextClick(element);
	}
public void doubleClick(WebDriver driver,WebElement element) {
	Actions actions=new Actions(driver);
     actions.doubleClick(element);
	}
public void mouseHover(WebDriver driver,WebElement element) {
	Actions actions=new Actions(driver);
    actions.moveToElement(element);
	}
public void dragAndDrop(WebDriver driver,WebElement drag,WebElement drop) {
	Actions actions=new Actions(driver);
	actions.dragAndDrop(drag, drop);
    }
public void clickInAnotherWay(WebDriver driver,WebElement element) {
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",element);
}
public void scrollWindow(WebDriver driver) {
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,350)", "");

	
}

}
