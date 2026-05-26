package Utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtilities {
	
	public static void takesscreenshot(WebDriver driver) throws IOException  {
		
		TakesScreenshot ts =(TakesScreenshot)driver;
	    File src = ts.getScreenshotAs(OutputType.FILE); 
	    File dest= new File("./puffs/flipkart.png");
	    FileHandler.copy(src, dest);
		
	}

}
