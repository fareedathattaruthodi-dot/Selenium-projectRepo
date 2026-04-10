package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base{
	HomePage homepage;
	ManageNewsPage managenewspage;
	@Test
	public void verifyUserIsAbleToAddNews() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0,0,"TestDataSheet");
		String passwordvalue = ExcelUtility.readStringData(0,1,"TestDataSheet");
	    LoginPage loginpage = new LoginPage(driver);
	    loginpage.enterUserNameValue(usernamevalue);
	    loginpage.enterPassWordValue(passwordvalue);
	    homepage= loginpage.clickSignInButton();
	    managenewspage=homepage.clickMoreInfoNewsLink();
	    managenewspage.clickNewButton();
	    String news=ExcelUtility.readStringData(1,0,"NewsSheet");
        managenewspage.enterNews(news);
	    managenewspage.clickSaveNewsButton();
	    boolean isAreaVisible=managenewspage.isTextAreaVisible();
	    Assert.assertTrue(isAreaVisible,Constant.NEWSERROR);
	    
	    
	    

		
		
	}

}
