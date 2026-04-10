package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {
	@Test(groups={"regression","smoke"},retryAnalyzer=retry.Retry.class)
	public void verifyUserLoginWithValiedCredentials() throws IOException {
		String userNameValue=ExcelUtility.readStringData(0, 0,"ProjectSheet");
		String passWordValue=ExcelUtility.readStringData(0, 1,"ProjectSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserNameValue(userNameValue).enterPassWordValue(passWordValue);
		loginpage.clickSignInButton();
		Boolean adminEnabled=loginpage.isadminEnablededButton();
		Assert.assertTrue(adminEnabled,Constant.INVALIEDINPUTDATASERROR );
		
	}
	@Test(groups= {"regression"})
	public void verifyUserLoginWithValiedUserNameAndInvaliedPassword() throws IOException {
		String userNameValue=ExcelUtility.readStringData(1, 0, "ProjectSheet");
		String passWordValue=ExcelUtility.readStringData(1, 1, "ProjectSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserNameValue(userNameValue);
		loginpage.enterPassWordValue(passWordValue);
		loginpage.clickSignInButton();
		Boolean titleDisplayed=loginpage.isTitleVisible();
		Assert.assertTrue(titleDisplayed,Constant.INVALIEDPASSWORDERROR);
		
	}
	@Test
	
	public void verifyUserLoginWithInvaliedUserNameAndValiedPassword() throws IOException {
	
		String userNameValue=ExcelUtility.readStringData(2, 0, "ProjectSheet");
		String passWordValue=ExcelUtility.readStringData(2, 1, "ProjectSheet");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserNameValue(userNameValue);
		loginpage.enterPassWordValue(passWordValue);
		loginpage.clickSignInButton();
		Boolean titleDisplayed=loginpage.isTitleVisible();
		Assert.assertTrue(titleDisplayed,Constant.INVALIEDUSERNAMEERROR);
	}
	@Test
	 public void verifyUserLoginWithInvaliedCredentials() throws IOException {
	 String userNameValue=ExcelUtility.readStringData(3, 0, "ProjectSheet");
	 String passWordValue=ExcelUtility.readStringData(3, 1, "ProjectSheet");
	 LoginPage loginpage=new LoginPage(driver);
	 loginpage.enterUserNameValue(userNameValue);
	 loginpage.enterPassWordValue(passWordValue);
	 loginpage.clickSignInButton();
	 String expected="Sign In";
	 String actual=loginpage.isButtonVisible();
	 Assert.assertEquals(actual, expected,Constant.INVALIEDCREDENTIALSERROR);
}
		
	

}
