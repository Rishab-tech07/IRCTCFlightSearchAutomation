package org.example.Loader;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    // Method to initialize Browser
    public static WebDriver startBrowser(String browserName) {
        if(browserName.equalsIgnoreCase("chrome")) {
            return new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")) {
            return new EdgeDriver();
        } else if(browserName.equalsIgnoreCase("firefox")){
            return new FirefoxDriver();
        }
        else {
        		System.out.print("Invalid browser name");
        }
        throw new RuntimeException("Invalid browser: " + browserName);
    }
}
