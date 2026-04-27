package stepDefinitions;


import io.cucumber.java.en.When;


public class CommonSteps {
	
	
	
	
	@When("User click on {string} page")
	public void user_click_on(String element) {
		// Implement the step definition to click on the specified element
	}
	
	@When("User enter {string} on page \"{string}\"")
	public void user_enter_on(String value, String page) {
		// Implement the step definition to enter the specified value on the specified page
	}
	
	

    @When("the user enters text {string} on {string}")
    public void userEntersTextOn(String value, String elementName) {
////        By locator = UiMap.by(elementName);
////        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
//        el.clear();
//        el.sendKeys(value);
    }


}
