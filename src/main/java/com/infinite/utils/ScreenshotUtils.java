package com.infinite.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class ScreenshotUtils 
{
	public static String captureScreenShot(WebDriver driver,String name)
	{
		try {
			File src=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String path= "Reports/screenshots/"+name+".png";
			FileHandler.copy(src, new File(path));
			return path;
			
		}catch (Exception e)
		{
			return e.getMessage();
		}
		
		
		
	}

}
