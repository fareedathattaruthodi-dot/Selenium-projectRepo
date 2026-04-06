package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends Base{
	HomePage homepage;
	@Test
	public void verifyWhetherUserIsAbleToLogOut() throws IOException {
		String usernameData=ExcelUtility.readStringData(0, 0,"TestDataSheet");
		String passwordData=ExcelUtility.readStringData(0, 1,"TestDataSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserNameValue(usernameData);
		loginpage.enterPassWordValue(passwordData);
		homepage=loginpage.clickSignInButton();
        homepage.clickAdminIcon();
        homepage.clickLogoutButton();
        String expected="7rmart supermarket";
		String actual=loginpage.isButtonVisible();
		Assert.assertEquals(actual,expected,Constant.LOGOUTERROR);
		
		
		
	}

}
