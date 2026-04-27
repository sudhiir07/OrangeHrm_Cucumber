package hooks;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.infinite.base.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseClass
{
		
	@Before
	public void beforeScenario(Scenario scenario)
	{
		System.out.println("Start test: "+scenario.getName());
		setup();
//		ExtentManager.setUp();
//		ExtentTestManager.startTest(scenario.getName());
	}
	
	@After
	public void afterScenario(Scenario scenario)
	{
		
		if(scenario.isFailed())
		{
			System.out.println("Failed test: "+scenario.getName());
	
			byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);	
			scenario.attach(screenshot, "image/png", "Screenshot");
		}
		else {
	        System.out.println("Passed test: " + scenario.getName());
	        byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
	        scenario.attach(screenshot, "image/png", "Screenshot");
	    }

		driver.quit();
	}

}
