package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ResultPage {

    WebDriver driver;

    public ResultPage(WebDriver driver) {
        this.driver = driver;
    }

    By flightNames = By.xpath("//div[@class='right-searchbarbtm-in']/div/div[2]");

    // Get all flights (single source of truth)
    private List<WebElement> getAllFlights() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(flightNames)
        );
    }

    // TEST USE:Method to print flight names
    public void printAllFlightNames() {
        List<WebElement> allFlights = getAllFlights();
        int index = 1;

        for (WebElement flight : allFlights) {
            System.out.println("=== Flight #" + index + " ===");
            System.out.println(flight.getText());
            System.out.println("=============================");
            index++;
        }

        System.out.println("Total Available Flights: " + allFlights.size());
    }

    // TEST USE:Method get the total count of Flights
    public int getFlightCount() {
        return getAllFlights().size();
    }
}