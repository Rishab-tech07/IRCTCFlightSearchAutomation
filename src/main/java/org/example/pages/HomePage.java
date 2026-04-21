package org.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.time.LocalDate;

public class HomePage {

    public WebDriver driver;
    public WebDriverWait wait;

    // All Locators used in methods to Locate elements In IRCTC site
    By fromCity = By.id("stationFrom");
    By toCity = By.id("stationTo");
    By depDateField = By.id("originDate");
    By selectTravelClass=By.xpath("//input[@id='noOfpaxEtc']");
    By travelClass = By.id("travelClass");
    By searchBtn = By.xpath("//button[normalize-space()='Search']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));   // Explicit Wait
    }

    // Method to Enter Origin City Name from dropdown
    public void enterFromCity(String FromName,String FullName) {
        WebElement from = driver.findElement(fromCity);
        from.click();
        from.clear();
        from.sendKeys(FromName);
        // Using Explicit to handle dynamic elements
        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//ul[@id='ui-id-1']//li[1]//div[contains(., '"+FullName+"')]"))
        );
        option.click();
    }

    // Method to Enter Destination City Name from dropdown
    public void enterToCity(String ToName,String ToFull) {
        WebElement to = driver.findElement(toCity);
        to.click();
        to.clear();
        to.sendKeys(ToName);
        WebElement option1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//ul[@id='ui-id-2']//li[1]//div[contains(., '"+ToFull+"')]")
                )
        );
        option1.click();
    }

    // Method to Enter Present Date from Calendar
    public void selectDeptDate() {
        WebElement web=driver.findElement(depDateField);

        int day = LocalDate.now().getDayOfMonth();

        String dayXpath = "//span[@class='act active-red']";

        try {
            WebElement dayElement = driver.findElement(By.xpath(dayXpath));
            Actions actions = new Actions(driver);
            actions.moveToElement(dayElement).click().perform();
        } catch (NoSuchElementException e) {
            // Fallback: If 'td' fails, try 'span' (common in some bootstrap versions)
            driver.findElement(By.xpath("//span[contains(@class, 'day') and text()='" + day + "']")).click();
        }
    }

    // Method to Enter TravelClass as Business from dropdown
    public void selectTravelClass(String classType){
        WebElement ret = driver.findElement(selectTravelClass);
        ret.click();

        WebElement tr = driver.findElement(travelClass);
        Select select =  new Select(tr);
        select.selectByVisibleText(classType);
    }

    // Method to Press SearchBtn
    public void clickSearchBtn(){
        WebElement search = driver.findElement(searchBtn);
        search.click();
    }
}