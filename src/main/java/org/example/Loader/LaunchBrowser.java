package org.example.Loader;

import org.example.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class LaunchBrowser  {

    protected static WebDriver driver;
    
    // SetUp Method where the browser launch
    @BeforeSuite
    public void setUp() {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the Browser Name:- ");       
//        String s=sc.nextLine();
        driver = BrowserFactory.startBrowser("chrome");
        driver.get(ConfigReader.get_Url());
        driver.manage().window().maximize();
//        sc.close();
    }

    @AfterSuite
    // TearDown Method that will run at the End
    public void teardown() throws InterruptedException {
        if(driver!=null){
            Thread.sleep(5000);
            driver.quit();
        }
    }
}
