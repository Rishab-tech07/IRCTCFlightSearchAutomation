package tests;

import org.example.Loader.LaunchBrowser;
import org.example.pages.ResultPage;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FlightCountTest extends LaunchBrowser {
	
	ResultPage res;
    @Test(priority = 4,dependsOnMethods = {"searchFlights"}) // TestCase to get Total Count
    public void getCount(){
        res=new ResultPage(driver);
        int flightCount=res.getFlightCount();
        res.printAllFlightNames();
        SoftAssert s= new SoftAssert();
        s.assertEquals(flightCount>0,"No Flights found");
        Reporter.log("Getting Total Flights");
    }
}
