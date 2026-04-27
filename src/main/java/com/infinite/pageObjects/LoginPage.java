package com.infinite.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.infinite.base.BaseClass;
import com.infinite.utils.CommonLib;

public class LoginPage extends BaseClass {
	WebDriver driver;
	WebDriverWait wait;
	CommonLib commonlib;
	boolean status;

	
	// Locators
	public By txt_userName = By.xpath("//input[@name='username']");
	public By txt_password = By.xpath("//input[@name='password']");
	public By btn_login = By.xpath("//button[normalize-space()='Login']");
	public By hdr_dashBoard = By.xpath("//span[contains(@class,'topbar-header')]/*[contains(@class,'topbar-header')]");
	public By errorAlert=By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
	
	
	// Constructor
		public LoginPage(WebDriver driver) {
			
			this.driver = driver;
			commonlib=new CommonLib();
		}


	// Actions

	public void enterUsername(String str_username) {
		status=commonlib.enterValue(txt_userName, str_username, "UserName");
				
		if (!status) 
		{
			extentReportFailStatement(str_username + " UserName should be enter", str_username + " User Name is not enter");
			Assert.fail("User Name not enter");
		}
		
			}

	public void enterPassword(String pwd) {
		status=commonlib.enterValue(txt_password, pwd, "Password");
		if (!status) 
		{
			extentReportFailStatement(pwd + " Password should be enter", pwd + " Password is not enter");
			Assert.fail("Password not enter");
		}
//		driver.findElement(txt_password).sendKeys(pwd);
	}

	public void clickLoginButton() {
		status=commonlib.click(btn_login, "LoginButton");
		if (!status) {
			extentReportFailStatement("Login button should be click ",
					"Login button is not clicked");
			Assert.fail("Login Button is not clicked");
		}
		
	}
	
	public String getLoginPageTitle() {
		return driver.getTitle();
		
	}
	
	public void launchLoginPage(String url) {
//		setup();
		status=commonlib.launchURL(url);
		if (!status) {
			extentReportFailStatement("Login page should be launch",
					"Login page is launch");
			Assert.fail("launch url is failed");
		}
		
	}

	public void validateErrorMessage(String MessageErrorAlert)
	
	{
		String alertError=commonlib.getText(errorAlert);
		if(!MessageErrorAlert.equals(alertError))
		{
			extentReportFailStatement(MessageErrorAlert+" Error message should be displayed", alertError+" Acutally Error message is displayed");
			Assert.fail("Login Button is not clicked");
		}
		
	}
	



	
	

}
