package com.infinite.utils;

import java.sql.DriverManager;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;
import com.infinite.base.BaseClass;

public class CommonLib extends BaseClass {
	Faker faker;
	public Select select;
	public boolean waitForElementVisible(Object byOrWebElement, int timeInSeconds) {
		bstatus = false;
		try {
			waitForPageLoad();
			waitForElementInvisible(By.xpath("//*[contains(@class,'loading-spinner')]"), maxTimeWait);
			wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
			if (byOrWebElement instanceof By) 
			{
				element = wait.until(ExpectedConditions.visibilityOfElementLocated((By) byOrWebElement));
				if (element != null)
					bstatus = true;
				else
					bstatus = false;
			} else if (byOrWebElement instanceof WebElement) {
				element = wait.until(ExpectedConditions.visibilityOf((WebElement) byOrWebElement));
//				element =wait.until(ExpectedConditions.visibilityOf((WebElement) byOrWebElement));
				if (element != null)
					bstatus = true;
				else
					bstatus = false;
			}
		} catch (Exception e) {
			return false;
		}

		return bstatus;

	}
	
	public boolean waitForElementInvisible(Object byOrWebElementType, int waitTime) {
		try {
			for (int i = 1; i <= waitTime; i++) {
				if (verifyElementDisplayed(byOrWebElementType))
					hardCodeWait(1);
				else if (verifyElementDisplayed(byOrWebElementType) && i == waitTime)
					return false;
				else
					return true;
			}
			return true;
		} catch (Exception e) {
			return true;
		}
	}
	
	public void hardCodeWait(int timeInSeconds) throws InterruptedException {
		Thread.sleep(timeInSeconds * 1000);
	}
	public boolean verifyElementDisplayed(Object byOrWebElement) {
		bstatus = false;
		try {
			waitForPageLoad();
//			bstatus = waitForElementVisible(byOrWebElement, maxTimeWait);
//			if(bstatus)
//			{	
			if (byOrWebElement instanceof By) {
			
					element = driver.findElement((By) byOrWebElement);
				} else if (byOrWebElement instanceof WebElement) {
					element = (WebElement) byOrWebElement;
				}
				if (element != null)
					bstatus = element.isDisplayed();
//			}else
//			{
//				extentReportFailStatement(byOrWebElement + " should be display", byOrWebElement + " not displayed");
//				return false;
//			}
				

		} catch (Exception e) {
			bstatus = false;
			return bstatus;
		}
		return bstatus;
	}
	
	
	public boolean selectDropDownValue(Object byOrWebElement, String options, String elementName) {
		try {
			bstatus = waitForElementVisible(byOrWebElement, maxTimeWait);
			if (bstatus) {
				element.click();
				bstatus = waitForElementVisible(
						By.xpath("//div[contains(@class,'select-dropdown') and @role='listbox']//*[normalize-space()='"
								+ options + "']"),
						maxTimeWait);
				if (bstatus) {
					element.click();
					extentReportPassStatement(options + " value should be selected from dropdown" + elementName,
							options + " value is selected from dropdown" + elementName);
					return true;
				} else {
					extentReportFailStatement(options + "value should be disaplyed in dropdown" + elementName,
							options + " value is not disaplyed in dropdown" + elementName);
					return false;
				}

			} else {
				extentReportFailStatement(elementName + " should be display", elementName + " not displayed");
				return false;
			}
		} catch (Exception e) {
			extentReportFailStatement(elementName + " should be display", elementName + " not displayed" + e);
			return false;
		}

	}

	public boolean click(Object byOrWebElement, String elementName) {
		boolean status = false;
		bstatus = false;
		try {
		bstatus = waitForElementVisible(byOrWebElement, maxTimeWait);
			if (bstatus) {
				element.click();
				extentReportPassStatement("Should click on '" + elementName + "'","Clicked on '" + elementName + "' Successfully");

				System.out.println("should click on elementname " + elementName + " is clicked on" + byOrWebElement);
				status = true;
			} else {
				extentReportFailStatement("Should click on '" + elementName + "'",
						"Not clicked on '" + elementName + "'. Due to expected element is not visible");

				System.out.println("should click on elementname " + elementName
						+ " is not clicked Due to element not visible :" + byOrWebElement);
				status = false;
			}

		} catch (Exception e) {
			System.out.println("should click on elementname " + elementName + " is not clicked " + "Due to " + e);
			return status;
		}
		return status;
	}
	
	public String getText(Object byOrWebElementType) {
		String text = null;

		try {
			boolean status = waitForElementVisible(byOrWebElementType, maxTimeWait);
			if (status) {
				text = element.getText().trim();
				return text;
			}

		} catch (Exception e) {
			return text;
		}

		return text;

	}
	public boolean waitForPageLoad() {
		bstatus = false;
		try {
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(maxTimeWait));
			bstatus = true;
		} catch (Exception e) {
			bstatus = false;
		}
		return bstatus;
	}
	
	public boolean selectRadiobutto(Object byorWebelementType,String elmentName)
	{
		return true;
	}
	
	public boolean enterValue(Object byOrWebElement, String value, String elementName) {
		boolean status = false;
		bstatus = false;
		
		if(value.isEmpty())
		{
			extentReportFailStatement("ActualValue should not be empty'" + value + "' in '" + elementName + "' field",
					"The actual value received is Null: '" + value+" in elementName");

			System.out.println("Value is empty or Null ");
			status = false;
		}
		try {
			bstatus = waitForElementVisible(byOrWebElement, maxTimeWait);
			if (bstatus) {
				
				if (!element.getAttribute("value").isEmpty())
					element.clear();
				
				element.sendKeys(value);
				extentReportPassStatement("Should enter '" + value + "' in '" + elementName + "' field",
						"Value '" + value + "' is entered in '" + elementName + "' field successfully");

				status = true;
			} else {
				extentReportFailStatement("Should enter '" + value + "' in '" + elementName + "' field",
						"Value '" + value + "' is not entered in '" + elementName + "' field. Due to '" + elementName
								+ "' is not visible");

				System.out.println(value + " is not entered due to element " + elementName + " is not visible");
				status = false;

			}

		} catch (Exception e) {
			extentReportFailStatement("Should enter '" + value + "' in '" + elementName + "' field",
					value + " is not entered in '" + elementName + "' field. Due to " + e);
			System.out.println(value + " is not entered. Due to " + e);

		}
		return status;

	}
	
	public boolean clickRadioButton(String elementName) {

		try {
			bstatus = waitForElementVisible(
					By.xpath("//label[normalize-space()='" + elementName + "']/span"), maxTimeWait);
			if (bstatus) 
			{
				element.click();
				extentReportPassStatement(elementName + " Radio button should be selected",
						elementName + " Radio button is clicked");
				return true;
				
				
			} else {
				extentReportFailStatement(elementName + " Radio button should be visible",
						elementName + " Radio button not visible");
				return false;
			}

		} catch (Exception e) {
			extentReportFailStatement(elementName + " Radio button should be selected",
					elementName + " Radio button is not selected"+e);
			return false;
		}

	}

	public String getFirstName() {
		faker = new Faker();
		return faker.name().firstName();
	}

	public String getLastName() {
		faker = new Faker();
		return faker.name().lastName();
	}
	
	public String getAttributeValue(Object byOrWebElement,String attributeName)
	{
		
		String value="";
		waitForPageLoad();
		if(byOrWebElement instanceof By)
		{
			element= driver.findElement((By) byOrWebElement);
					
		}else if(byOrWebElement instanceof WebElement)
		{
			element= (WebElement)byOrWebElement;
		}
		if(element!=null)
		{
			value =element.getAttribute(attributeName);
		}
		return value;
		
		
	}
	

	public boolean selectOptionByValue(Object byOrWebElement, String value, String elementName)
	{
		bstatus = false;
		try {
			bstatus = waitForElementVisible(byOrWebElement, maxTimeWait);
			if(bstatus)
			{
				select = new Select(element);
				select.selectByValue(value);
				extentReportPassStatement("Should select '"+value+"' from '"+elementName+"' Dropdown", "'"+value+"' is selected from '"+elementName+"' dropdown ");
				return bstatus;
			}
			else
			{
				extentReportFailStatement("Should select '"+value+"' from '"+elementName+"' Dropdown", "'"+value+"' is not selected from '"+elementName+"' dropdown ");
				return bstatus;
			}
		} catch (Exception e) {
			extentReportFailStatement("Should select '"+value+"' from '"+elementName+"' Dropdown", "'"+value+"' is not selected from '"+elementName+"' dropdown. Due to:: "+e);
			return bstatus;
		}
	}
	
	public boolean launchURL(String url) {
		bstatus = false;
        try {
        	BaseClass.driver.get(url);
        	BaseClass.driver.manage().window().maximize();
            System.out.println("URL launched successfully: " + url);
            extentReportPassStatement("should be Launch "+url,"Launch the url "+url);
			return bstatus=true;
           
            
        } catch (Exception e) {
        	extentReportFailStatement("should be launch "+url,"Launch the url failed "+e);
            System.out.println("Failed to launch URL: " + e);
            return bstatus=false;
        }
    }
	
	

public void handleBrowserAlert(String action) 
{
    WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
    wait.until(ExpectedConditions.alertIsPresent());
    Alert alert = DriverFactory.getDriver().switchTo().alert();

    switch (action.toLowerCase()) {
        case "ok":
        	alert.accept();
            break;
        case "Delete":
            alert.accept();
            break;
            
        case "cancel":
        case "dismiss":
            alert.dismiss();
            break;

        default:
            throw new RuntimeException("Invalid action for alert: " + action);
    }
}





}
