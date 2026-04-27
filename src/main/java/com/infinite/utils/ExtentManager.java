package com.infinite.utils;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import com.relevantcodes.extentreports.ExtentReports;
//import com.relevantcodes.extentreports.ExtentTest;

public class ExtentManager {
	
	
	public static ExtentReports extent;
	public static ExtentTest test;
	
	public static ExtentReports setUp()
	{
		if(extent ==null)
		{
			ExtentSparkReporter spark= new ExtentSparkReporter("target/ExtentReport.html");
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("BDD Test Results");
			extent= new ExtentReports();
			extent.attachReporter(spark);
			
			extent.setSystemInfo("OrangeHrm ", "BDD Framework");
			
		}
		return extent;
	}
	

}
