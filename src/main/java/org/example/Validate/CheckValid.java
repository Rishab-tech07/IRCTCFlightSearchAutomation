package org.example.Validate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckValid {

    public WebDriver driver;

    By originXpath = By.xpath("//div[@class='right-searchbarbtm-in']/div[2]/span");
    By destXpath = By.xpath("//div[@class='right-searchbarbtm-in']/div[3]/span");
    By dateXpath= By.xpath("//div[@class='active slick-slide slick-current slick-active']/a/span");
    
    public CheckValid(WebDriver driver){
        this.driver=driver;
    }

    // Method to Validate The Entered City is Correct or not
    public String ValidateFromCity(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement option = wait.until(
                ExpectedConditions.presenceOfElementLocated(originXpath));
        String origin=option.getText();
        return origin;
    }

    // Method to Validate The Entered City is Correct or not
    public String ValidateToCity(){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement option = wait.until(
                ExpectedConditions.presenceOfElementLocated(destXpath));
        String destination=option.getText();
        return destination;
    }

}
