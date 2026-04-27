package com.infinite.pageObjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.infinite.utils.CommonLib;
public class SideMenu 
{
	
	WebDriver driver;
	WebDriverWait wait;
	CommonLib commonlib;
	
	public SideMenu(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(this.driver, this);
		commonlib=new CommonLib();
	}
	
	// Locators
		public By link_PIM = By.xpath("//a/span[normalize-space()='PIM']");
		public By link_Admin = By.xpath("//a[normalize-space()='Admin']");
		public By link_Recruitment = By.xpath("//a[normalize-space()='Recruitment']");
		public By link_Claim = By.xpath("//a/span[normalize-space()='Claim']");
		public By header_text = By.xpath("//span[contains(@class,'topbar-header')]/*[contains(@class,'topbar-header')]");
	
	// actions
	
		public void clickOnPIM()
		{
			commonlib.click(link_PIM, "Link_PIM");
//			
////			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
//			WebElement linkPIM = wait.until(ExpectedConditions.visibilityOfElementLocated(link_PIM));
//////
////			linkPIM.click();
//			String a=commonlib.getText(header_text);
////			System.out.println(a);
//				
						
		}
		
		public void clickOnCliam(String cliam)
		{
			commonlib.click(link_Claim, cliam);
//			
//			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//			WebElement linkPIM = wait.until(ExpectedConditions.visibilityOfElementLocated(link_PIM));
////
//			linkPIM.click();
//			String a=commonlib.getText(header_text);
//			System.out.println(a);
//				
						
		}
		
		public void navigateToSideMenu(String elementName)
		{
			if(elementName.equals("Claim"))
			{
				commonlib.click(link_Claim, elementName);
			}else if(elementName.equals("PIM"))
			{
				commonlib.click(link_PIM, elementName);
			}else if(elementName.equals("Recruitment"))
			{
				commonlib.click(link_Recruitment, elementName);
			}else if(elementName.equals("Admin"))
			{
				commonlib.click(link_Admin, elementName);
			}
			else
			{
				System.out.println("No Element found");
			}
						
		}
		
		
		}
		
		

