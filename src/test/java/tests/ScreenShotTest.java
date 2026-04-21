package tests;

import java.io.File;

import org.example.Loader.LaunchBrowser;
import org.example.utils.ScreenshotUtil;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ScreenShotTest extends LaunchBrowser {
	
	// Method to test screenshot is present or not
    @Test(priority = 5,dependsOnMethods = {"searchFlights"}) 
    public void validateScreenShot() {

        SoftAssert softAssert = new SoftAssert();
        String path = ScreenshotUtil.captureScreenShot(driver, "flightPagePhoto");
        File file = new File(path);	
        softAssert.assertTrue(file.exists(),"Screen shot not taken");
        Reporter.log("Available Flights ScreenShot");
        softAssert.assertAll();
       
    }
}
