package com.infinite.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.infinite.base.BaseClass;
import com.infinite.utils.CommonLib;

//import com.infinite.utils.CommonLib;
public class AddEmployee extends BaseClass {

	WebDriver driver;
	WebDriverWait wait;
	CommonLib commonlib;
	boolean status;

	public By lnk_PIM = By.xpath("//a[normalize-space()='PIM']");
	public By lnk_addEmployee = By.xpath("//a[normalize-space()='Add Employee']");
	public By lnk_employeeList = By.xpath("//a[normalize-space()='Employee List']");

	public By txt_firstName = By.xpath("//input[@name='firstName']");
	public By txt_lastName = By.xpath("//input[@name='lastName']");
	public By txt_middleName = By.xpath("//input[@name='middleName']");
	public By input_empId = By
			.xpath("//label[normalize-space()='Employee Id']/../..//input[contains(@class,'input--active')]");
	public By btn_save = By.xpath("//button[normalize-space()='Save']");
	public By txt_employeeId = By
			.xpath("//label[normalize-space()='Employee Id']/parent::div//following-sibling::div//input");

	public By hdr_dashBoard = By.xpath("//span[contains(@class,'topbar-header')]/*[contains(@class,'topbar-header')]");
	public By dropdown_jobTitle = By.xpath("//label[normalize-space()='Job Title']/../following-sibling::div//i");

	public By toastAlert = By.xpath("//*[contains(@class,'oxd-toast--success')]");

	public By btn_Search = By.xpath("//button[normalize-space()='Search']");

	public By txt_recordFound = By.xpath("//span[normalize-space()='(1) Record Found']");

	public String editDynamicRecord = "//*[@role='table']//div[normalize-space(text())='Dynamic']/../following-sibling::div//button/i[contains(@class,'pencil')]";
	public String deleteDynamicRecord = "//*[@role='table']//div[normalize-space(text())='Dynamic']/../following-sibling::div//button/i[contains(@class,'trash')]";
	public String confirmDeleteButton = "//button[normalize-space()='Yes, Delete']";

	// Constructor
	public AddEmployee(WebDriver driver) {

		this.driver = driver;
		commonlib = new CommonLib();
	}

	public void navaigateToAddEmployeePage() {
		clickonPIM();

		clickAddEmployee();

	}

	public void clickonPIM() {
		status = commonlib.click(lnk_PIM, "PIM");

		if (!status) {
			extentReportFailStatement("PIM Link should be available after Add employee page",
					"PIM is not available after add employee page");
			Assert.fail("PIM Button is not clicked");
		}
//		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement pim = wait.until(ExpectedConditions.visibilityOfElementLocated(lnk_PIM));
//		pim.click();
	}
	
	public void clickAddEmployee() {
		status = commonlib.click(lnk_addEmployee, "AddEmployee");
		if (!status) {
			extentReportFailStatement("Add Employee Button should be available after Add employee page",
					"Add Employee is not available after add employee page");
			Assert.fail("Add Employee Button is not clicked");
		}

//		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(lnk_addEmployee));
//		driver.findElement(lnk_addEmployee).click();
	}

	public String getEmployeeId() {
		EmpId = commonlib.getAttributeValue(txt_employeeId, "value");
//		employeeId = driver.findElement(txt_employeeId).getAttribute("value");
		System.out.println("Employee ID: " + EmpId);

		if (EmpId != null) {
			extentReportPassStatement(EmpId + " Employee Id should be fetch succesfully from Employee Addpage " + EmpId,
					EmpId + " is the fetch successfully from Employee");
		} else {
			extentReportFailStatement(EmpId + " Employee Id should not be fetch succesfully from Employee",
					EmpId + " Employee id is the not fetched from Employee");

		}

		return EmpId;
	}

	public void selectDropdownjobTitle(String value) {
		commonlib.selectDropDownValue(dropdown_jobTitle, "Automation Tester", "Job Title");
	}

	public void enterFirstName() {
		firstName = commonlib.getFirstName();
		status = commonlib.enterValue(txt_firstName, firstName, "First Name");
		if (!status) {
			extentReportFailStatement(firstName + " FirstName should be enter", firstName + " FirstName is not enter");
			Assert.fail("First Name not enter");
		}
	}

	public void enterLastName() {
		lastName = commonlib.getLastName();
		status = commonlib.enterValue(txt_lastName, lastName, "Last Name");
		if (!status) {
			extentReportFailStatement(lastName + "LastName should be enter", lastName + "LastName is not enter");
			Assert.fail("Last Name not enter");
		}
		getEmployeeId();
	}

	public void enterEmpID(String EmployeeID) {
		EmployeeID = EmpId;
		System.out.println("Enter Employee Id: " + EmpId);
		status =commonlib.enterValue(input_empId, EmployeeID, "Employee Id");
		if (!status) {
			extentReportFailStatement(EmployeeID + "Employee ID should be enter", EmployeeID + "Employee ID is not enter");
			Assert.fail("Employee ID not enter");
		}

	}

	public void clickSaveButton() {
		status = commonlib.click(btn_save, "Save");
		if (!status) {
			extentReportFailStatement("Save button should be available in Employee list tab",
					"Save button is there in Employee list tab");
			Assert.fail("Save Button is not clicked");
		}

//		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(lnk_addEmployee));
//		driver.findElement(lnk_addEmployee).click();
	}

	public void ValidateSuccessToastMessage() {
		status = commonlib.verifyElementDisplayed(toastAlert);
		if (!status) {
			extentReportFailStatement("Toast Alert should be display in Employee list tab",
					"Toast Alert is there in Employee list tab");
			Assert.fail("Toast Alert not disaplayed");
		}
	}

	public void clickSearchButton() {
		status = commonlib.click(btn_Search, "Search");
		if (!status) {
			extentReportFailStatement("Search button should be available in Employee list tab",
					"Search button is there in Employee list tab");
			Assert.fail("Search Button is not clicked");
		}

	}

	public String recordUnique() {
		return commonlib.getText(txt_recordFound);
	}

	public void clickEmployeeList() {
		status = commonlib.click(lnk_employeeList, "Employee list");
		if (!status) {
			extentReportFailStatement("Employee List should be available in Employee list tab",
					"Employee List tab is there in Employee list tab");
			Assert.fail("Add Employee Button is not clicked");
		}

	}

	public void clickDeleteEmployee() {
		status = commonlib.click(By.xpath(deleteDynamicRecord.replace("Dynamic", EmpId)), "Delete");

		if (!status) {
			commonlib.handleBrowserAlert("Delete");
//			commonlib.click(confirmDeleteButton, "Yes, Delete Button");

			extentReportFailStatement("Delete should be available in Employee list tab",
					"Delete button is there in Employee list tab");
			Assert.fail("Delete Button is not clicked");
		}

	}

	public void clickEditEmployee() {
		status = commonlib.click(By.xpath(editDynamicRecord.replace("Dynamic", EmpId)), "Edit");

		if (!status) {

			extentReportFailStatement("Edit should be available in Employee list tab",
					"Edit button is there in Employee list tab");
			Assert.fail("Edit Button is not clicked");
		}

	}

}
