package com.infinite.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
//import io.cucumber.junit.Cucumber;
//import io.cucumber.
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/resources/Features",
		glue={"stepDefinitions","hooks"},
		monochrome= true,

		
		 plugin= {"pretty","html:target/cucumber-reports.html"}, 
		tags = "@Smoke7"
		
		
		)
public class TestRunner extends AbstractTestNGCucumberTests

{

}
