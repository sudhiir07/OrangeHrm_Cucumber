package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.infinite.base.BaseClass;
import com.infinite.pageObjects.LoginPage;
import com.reusablelib.ExcelUtil;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class LoginSteps 
{
//	private WebDriver driver;
	public LoginPage login;
	private static String title;
	String excelPath = "src/test/resources/OHRM.xlsx";



	@Given("User is on the login page")
	public void i_am_on_the_login_page() {
		
		login=new LoginPage(BaseClass.driver);
		login.launchLoginPage("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
		
	}
	@Given("User is on the login page of OrangeHRM")
	public void user_is_on_the_login_page_of_orange_hrm() {
		
		i_am_on_the_login_page();
		user_enter_valid_username("Admin");
		user_enter_valid_password("admin123");
		i_click_on_the_login_button();

		
	}

	@When("User enter valid username {string}")
	public void user_enter_valid_username(String username) {
		login.enterUsername(username);
	}


	@And("User enter valid password {string}")
	public void user_enter_valid_password(String password) {
		login.enterPassword(password);
	}


	@And("User click on the login button")
	public void i_click_on_the_login_button() {
		login.clickLoginButton();

	}

	
	@Then("User gets the title of the page")
	public void user_gets_the_title_of_the_page() {
		title = login.getLoginPageTitle();
	}


	@And("page title should be {string}")
	public void page_title_should_be(String expectedTitleName) {
		Assert.assertTrue(title.contains(expectedTitleName));
	}

	@When("User enter username {string}")
	public void user_enter_username(String userName) {

		login.enterUsername(userName);
	}

	@And("User enter password {string}")
	public void user_enter_password(String password) {

		login.enterPassword(password);

	}

	@Then ("User closed browser")
	public void user_closed_browser() {

		BaseClass.driver.close();

	}
	
	@Then("User should be validate error message {string}")
	public void user_should_be_validate_error_message(String errorMessage) 
	{
		login.validateErrorMessage(errorMessage);
		
		
	}
	

	@When ("user enters username {string} and password {string}")
    public void enterCredentials(String uname, String pass) {

        if (uname.equals("Excel")) {
            uname = ExcelUtil.getCellData(excelPath, "Login", 1, 0); // row 1, col 0
            System.out.println("Cell data : "+ uname);
        }
        if (pass.equals("Excel")) {
            pass = ExcelUtil.getCellData(excelPath, "Login", 1, 1); // row 1, col 1
        }

        login.enterUsername(uname);
        login.enterPassword(pass);
    }




}
