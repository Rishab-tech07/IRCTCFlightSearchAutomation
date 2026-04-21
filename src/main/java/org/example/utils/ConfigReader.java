package org.example.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    //Way To read data from .properties file
    static Properties ps;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/object.properties");
            ps = new Properties();
            ps.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to get URL from .properties
    public static String get_Url(){
        return ps.getProperty("baseUrl");
    }

    // Method to get origin code Name from .properties
    public static String getFromName(){
        return ps.getProperty("FromName");
    }

    // Method to get Full origin from .properties
    public static String getFromFullName(){
        return ps.getProperty("FromFull");
    }

    // Method to get destination code name from .properties
    public static String getToName(){
        return ps.getProperty("ToName");
    }

    // Method to get full destination name from .properties
    public static String getToFullName(){
        return ps.getProperty("ToFull");
    }

    // Method to get travel class from .properties
    public static String getTravelClass(){
        return  ps.getProperty("classType");
    }

    // Method to get screenshot path from .properties
    public static String getScreenShotPath(){
        return ps.getProperty("screenShot");
    }

    // Method to get file name from .properties
    public static String getFileName(){
        return ps.getProperty("screenShot");
    }
    public static String getExpectedTitle(){
        return ps.getProperty("expectedTitle");
    }
}
