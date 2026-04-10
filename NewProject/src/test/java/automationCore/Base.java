package automationCore;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;

import constants.Constant;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;





import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;


public class Base {
	Properties pro;
	
	public WebDriver driver;
	@BeforeMethod
	@Parameters("browsers")
	
	public void browserInitialisation(String browser) throws Exception {
		try {
			pro = new Properties();
			FileInputStream fileinputstream = new FileInputStream(Constant.CONFIGFILE);
			pro.load(fileinputstream);
		} catch (Exception e) {
			System.out.println("File not found");
		}
		

		if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else{
			throw new Exception("Browser not supported");
			
		}
		/*else if(browsers.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver();
            driver=new EdgeDriver();
		}*/
		driver.get(pro.getProperty("url"));

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	}
	//@AfterMethod
	
	public void closeBrowser() {
		driver.quit();
	}
	

}
