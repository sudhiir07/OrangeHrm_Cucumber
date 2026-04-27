package stepDefinitions;

import com.infinite.base.BaseClass;
import com.infinite.pageObjects.DashboardPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class DashboardPageSteps{
	
	public DashboardPage dashboard = new DashboardPage(BaseClass.driver);
	
//	dashboard = new DashboardPage(BaseClass.driver);
	@Given("User is on the dashboard page")
	public void i_am_on_the_dashboard_page() {
		

		
		dashboard.verifyDashboardHomePage();

	}
	@Then("User logout from dashboard page")
	public void user_click_on_logout_from_home_page() {
		
		dashboard.click_on_userDropdown();
		dashboard.click_on_Logout();

	}

}
