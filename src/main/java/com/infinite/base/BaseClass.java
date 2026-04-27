package com.infinite.base;

import java.io.File;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class BaseClass 
{
	public static WebDriver driver;
	public static WebDriverWait wait;
	public boolean bstatus;
	public WebElement element;
	public int mediumTimeWait = 30;
	public int maxTimeWait = 60;
	public SoftAssert softAssert;
	public String reportLocation = System.getProperty("user.dir") + File.separator + "Reports" + File.separator+"screenshots";
	boolean passStepScreenshotStatus = true;
	public ExtentTest logger;
	public ExtentReports reports;
	public String firstName;
	public String lastName;
	public String EmpId;



	public void setup() {
		
//		if(driver==null)
//		{
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
//		}
		
		
	}
	public void tearDown() {
		driver.quit();
	}
	
	public void createSoftAssertionInstance()
	{
		SoftAssert assertion = new SoftAssert();
		this.softAssert = assertion;
	}

	public void softAssertionAll()
	{
		this.softAssert.assertAll();
	}

	public void extentReportPassStatement(String expected,String actual)
	{
		try
		{
			if(passStepScreenshotStatus)
			{
				System.out.println(actual);
				logger.log(LogStatus.PASS, expected,actual+logger.addScreenCapture(takeScreenshot()));
			}
			else
			{
				System.out.println(actual);
				logger.log(LogStatus.PASS, expected,actual);
			}
			softAssertionTrue(actual);
		}
		catch(Exception e)
		{

		}
	}

	public void extentReportFailStatement(String expected, String actual)
	{
		try
		{
			System.out.println(actual);
			logger.log(LogStatus.FAIL, expected,actual+logger.addScreenCapture(takeScreenshot()));
			softAssertionFalse(actual);
		}
		catch(Exception e)
		{

		}
	}

	public String takeScreenshot()
	{
		String imageName = null;
		try
		{
			UUID uuid = UUID.randomUUID();
			imageName=  uuid+".png";
			File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(srcFile, new File(reportLocation+"_"+File.separator+imageName));

		}
		catch(Exception e)
		{
			return imageName;
		}
		return imageName;
	}

	public void softAssertionTrue(String message)
	{
		softAssert.assertTrue(true, message);
	}

	public void softAssertionFalse(String message)
	{
		softAssert.assertTrue(false, message);
	}

	
}


