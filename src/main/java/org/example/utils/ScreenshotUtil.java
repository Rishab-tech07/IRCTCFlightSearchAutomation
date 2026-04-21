package org.example.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtil {
	
	// Method for taking screenshot 
    public static String captureScreenShot(WebDriver driver,String fileName){
    		String path = ConfigReader.getScreenShotPath()+fileName+".png";
        try{
            TakesScreenshot ts=(TakesScreenshot) driver;								
            File src=ts.getScreenshotAs(OutputType.FILE);
            File dest=new File(path);
            Files.copy(src.toPath(),dest.toPath());
        } catch (Exception e){
            e.printStackTrace();
        }
        return path;
    }
}
