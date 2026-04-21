package tests;

import org.example.Loader.LaunchBrowser;
import org.example.utils.ConfigReader;
import org.example.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LandingPageTest extends LaunchBrowser {
	
	// Method to verify the landing Page is correct or not
	 @Test(priority = 1)
	    public void verifyLandingPage() {

	        String expectedUrl = ConfigReader.get_Url();

	        // Verify URL and title
	        try {
		        String actualUrl = driver.getCurrentUrl();
		        Assert.assertTrue(actualUrl.equals(expectedUrl),
		                "Landing page URL is incorrect");
		        String actualTitle = driver.getTitle();
		        Assert.assertTrue(actualTitle.equals(ConfigReader.getExpectedTitle()),
		                "Landing page title is incorrect");
		        System.out.println("Landing page verification successful");
		        Reporter.log("Landing Page Verification Successfull");
	        } catch(AssertionError e) {
	        		Reporter.log("Verification of Url Or Title Failed");
	        		ScreenshotUtil.captureScreenShot(driver, "LandinPagetitleorUrlFail");
	        		Assert.fail();
	        		
	        }

	    }
}
