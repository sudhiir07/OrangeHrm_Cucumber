package stepDefinitions;
import com.infinite.base.BaseClass;

import com.infinite.pageObjects.SideMenu;

import io.cucumber.java.en.*;
public class SideMenuNavigations{
	
	private SideMenu sidemenu = new SideMenu(BaseClass.driver);
	
	@When("User click on the PIM sideMenu")
	public void user_click_on_the_pim_side_menu() 
	{
		
		sidemenu.clickOnPIM();
	}
	
	
	
	@And("User navigates to side menu {string}")
	public void user_navigates_to_side_menu(String elementName) 
	{
			
			sidemenu.navigateToSideMenu(elementName);
		
	 }


}
