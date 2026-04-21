package tests;

import org.example.Loader.LaunchBrowser;
import org.example.pages.HomePage;
import org.example.utils.ConfigReader;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class FlightSearchTest extends LaunchBrowser {
    HomePage homePage;
    
    @Test(priority = 2) // TestCase for SearchFlights
    public void searchFlights() {
        homePage=new HomePage(driver);
        homePage.enterFromCity(ConfigReader.getFromName(),ConfigReader.getFromFullName());
        homePage.enterToCity(ConfigReader.getToName(),ConfigReader.getToFullName());
        homePage.selectDeptDate();
        homePage.selectTravelClass(ConfigReader.getTravelClass());
        homePage.clickSearchBtn();
        Reporter.log("Created Search Flights");
    }

}