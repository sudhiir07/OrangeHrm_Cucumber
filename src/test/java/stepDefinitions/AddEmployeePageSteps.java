package stepDefinitions;

import com.infinite.base.BaseClass;
import com.infinite.pageObjects.AddEmployee;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddEmployeePageSteps   {

	private AddEmployee employee; 

	@When("User navigates to Add Employee page")
	public void user_navigates_to_add_employee_page() {
		
		employee = new AddEmployee(BaseClass.driver);
		employee.navaigateToAddEmployeePage();

	}
	@When("User click on the {string} button")
	public void user_click_on_the_button(Object element) {
		if (element.equals("SearchButton"))
			employee.clickSearchButton();
		else if (element.equals("SaveButton")) {
			employee.clickSaveButton();
		}else if(element.equals("Delete"))
		{
			employee.clickDeleteEmployee();
		}else if(element.equals("Edit"))
		{
			employee.clickEditEmployee();
		}

	}

	@Then("User should be navigated to the {string} page")
	public void user_should_be_navigated_to_the_page(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("User enter in the First Name field")
	public void user_enter_in_the_first_name_field() {
		employee.enterFirstName();

	}

	@And("User enter in the Last Name field")
	public void user_enter_in_the_last_name_field() {
		employee.enterLastName();
		
	}

	@And("User click on the Save button")
	public void user_click_on_the_save_button() {
		employee.clickSaveButton();
	}

	@Then("User should see a success toast message")
	public void user_should_see_a_success_toast_message() {

		employee.ValidateSuccessToastMessage();

	}

	@When("User enter in the {string} field")
	public void user_enter_in_the(String element) {

		if (element.equals("EmployeeId")) {
			
			employee.enterEmpID(element);
				
		}

		else if (element.equals("First Name")) {
			employee.enterFirstName();
		}else if (element.equals("Last Name")) {
			employee.enterLastName();
		}


	}
	
	@When("User enter {string} in the {string} field")
	public void user_enter_in_the(String value,String element) {

		if (element.equals("EmployeeId")) {
			
			employee.enterEmpID(value);
				
		}

		else if (element.equals("First Name")) {
			employee.enterFirstName();
		}else if (element.equals("Last Name")) {
			employee.enterLastName();
		}


	}

	@When("User click on the {string} link")
	public void user_click_on_the(String element) {
		if (element.equals("EmployeeList"))
			employee.clickEmployeeList();
		else if (element.equals("AddEmployee")) {
			employee.clickAddEmployee();
		}
	}

	@Then("User should see exactly {string} record in the results table")
	public void i_should_see_exactly_record_in_the_results_table(String element) {
		
		String uniqueRecord=employee.recordUnique();
//		System.out.println(uniqueRecord);
		if(element.equals(uniqueRecord))
			
		{
			employee.extentReportPassStatement(element, uniqueRecord);
		}
		
	}

}
