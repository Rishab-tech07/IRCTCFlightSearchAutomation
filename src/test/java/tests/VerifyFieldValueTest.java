package tests;

import org.example.Loader.LaunchBrowser;
import org.example.Validate.CheckValid;
import org.example.utils.ConfigReader;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

// Method to check the Field Values are correct or not
public class VerifyFieldValueTest extends LaunchBrowser {
	CheckValid checkValid;
	 @Test(priority = 3,dependsOnMethods = {"searchFlights"})
	    public void VerifyOriginAndDestinationName() {

	        SoftAssert softAssert = new SoftAssert();
	        checkValid = new CheckValid(driver);

	        // From City Validation
	        String origin = checkValid.ValidateFromCity();
	        softAssert.assertEquals(
	                origin,
	                ConfigReader.getFromFullName(),
	                "From City mismatch"
	        );

	        // To City Validation
	        String dest = checkValid.ValidateToCity();
	        softAssert.assertEquals(
	                dest,
	                ConfigReader.getToFullName(),
	                "To City mismatch"
	        );
	        Reporter.log("Field Value Verification Complete");
	        softAssert.assertAll();
	    }
}
