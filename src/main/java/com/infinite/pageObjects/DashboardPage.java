package com.infinite.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.infinite.base.BaseClass;
import com.infinite.utils.CommonLib;

public class DashboardPage extends BaseClass{

	WebDriver driver;
	WebDriverWait wait;
	CommonLib commonlib;
	boolean status;
	// Locators

	public By header_text = By.xpath("//span[contains(@class,'topbar-header')]/*[contains(@class,'topbar-header')]");
	public By userdropdown = By.xpath("//P[contains(@class,'userdropdown')]");
//	public By link_logout = By.xpath("//a[normalize-space()='Logout']");
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	private WebElement link_logout;
	// Constructor
	public DashboardPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this); // Initialize PageFactory
		commonlib=new CommonLib();

	}

	// Actions

	public void verifyDashboardHomePage() {
		boolean status=commonlib.verifyElementDisplayed(header_text);
		if(status)
		{
			String header=commonlib.getAttributeValue(header_text, "text");
			if(header.equals("Dashboard"))
			{
				softAssertionTrue("Dashboard title succesfully ");
			}
		}
		

	}

	public void click_on_userDropdown() {
		
		boolean status=commonlib.click(userdropdown, "Userdropdown");
		if (!status) {
			extentReportFailStatement("User dropdown should be click ",
					"User dropdown is not clicked");
			Assert.fail("User dropdown is not clicked");
		}
		
	}

	public void click_on_Logout() {
//	wait.until(ExpectedConditions.elementToBeClickable(link_logout)).click();
//		link_logout.click();
		boolean status=commonlib.click(link_logout, "Logout");
		if (!status) {
			extentReportFailStatement("Logout should be click ",
					"Logout is not clicked");
			Assert.fail("Logout is not clicked");
		}
		
	}

}
