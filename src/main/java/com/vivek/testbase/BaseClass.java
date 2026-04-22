package com.vivek.testbase;

import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.vivek.util.ConfigReader;
import com.vivek.util.ExtentReportUtil;
import com.vivek.util.TestUtil;

public class BaseClass {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    protected WebDriver driver;
    protected static WebDriverWait wait;
    protected Logger logger;
    public static Properties prop;

    @BeforeClass
    public void setUp() {

        logger = LogManager.getLogger(this.getClass());
        logger.info("========== Test Execution Started ==========");

        try {
            prop = ConfigReader.getProperties();

            // ================= BROWSER =================
            String browserName = prop.getProperty("browser");

            if (browserName == null || browserName.isEmpty()) {
                throw new RuntimeException("Browser value missing in config.properties");
            }

            switch (browserName.toLowerCase().trim()) {

                case "chrome":
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");
                    driver = new ChromeDriver(options);
                    break;

                case "firefox":
                    driver = new FirefoxDriver();
                    break;

                case "edge":
                    driver = new EdgeDriver();
                    break;

                case "safari":
                    driver = new SafariDriver();
                    break;

                default:
                    throw new RuntimeException("Invalid browser: " + browserName);
            }

            tlDriver.set(driver);

            // ================= URL =================
            String url = prop.getProperty("url");

            if (url == null || url.isEmpty()) {
                throw new RuntimeException("URL missing in config.properties");
            }

            driver.get(url);
            driver.manage().window().maximize();

            // ================= TIMEOUTS =================
            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGELOADTIMEOUT));

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(TestUtil.IMPLCITWAItTIMEOUT));

            // ================= EXPLICIT WAIT =================
            String waitTime = prop.getProperty("explicitwait");

            int explicitWait = (waitTime != null && !waitTime.isEmpty())
                    ? Integer.parseInt(waitTime)
                    : 15; // default fallback

            wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));

            logger.info("Browser launched successfully");

        } catch (Exception e) {
            logger.error("Error during setup: " + e.getMessage());
            throw e;
        }
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        // THIS LINE CREATES REPORT FILE
        ExtentReportUtil.flushReport();
    }
    
    
//    @AfterClass
//    public void tearDown() {
//
//        logger.info("========== Test Execution Finished ==========");
//
//        try {
//            if (driver != null) {
//                driver.quit();
//                tlDriver.remove();
//                logger.info("Browser closed successfully");
//            }
//        } catch (Exception e) {
//            logger.error("Error during teardown: " + e.getMessage());
//        }
//    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public WebDriverWait getWait() {
        return wait;
    }

    // ================= RANDOM DATA =================
    public String randomString() {
        return RandomStringUtils.randomAlphabetic(6);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(4);
    }

    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphanumeric(8);
    }
}






































//package com.vivek.testbase;
//
//import java.time.Duration;
//import java.util.Properties;
//
//import org.apache.commons.lang3.RandomStringUtils;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.safari.SafariDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//
//import com.vivek.util.ConfigReader;
//import com.vivek.util.TestUtil;
//
//public class BaseClass {
//
//    // ThreadLocal for parallel execution (IMPORTANT)
//    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
//
//    protected WebDriver driver;
//    protected static WebDriverWait wait;
//    protected Logger logger;
//    public static Properties prop;
//    // ===================== SETUP =====================
//    @BeforeClass
//    public void setUp() {
//
//        logger = LogManager.getLogger(this.getClass());
//        logger.info("========== Test Execution Started ==========");
//
//        try {
//        	prop=ConfigReader.getProperties();
//        	String browserName=prop.getProperty("browser");// firefox
//        	//toLowerCase  --> Converts all of the characters in this String to lowercase 
//        	//trim() --> trim extra white space before/ leading and after/ training string. but between 2 words 
//        	switch (browserName.toLowerCase().trim()) {
//			case "firefox":
//				driver= new FirefoxDriver();
//				break;
//			case "chrome":
//				
//	            ChromeOptions options = new ChromeOptions();
//	            options.addArguments("--start-maximized");
//
//	            driver = new ChromeDriver(options);
//	            tlDriver.set(driver);
//				break;	
//			case "edge":
//				driver= new EdgeDriver();
//				break;
//			case "safari":
//				driver= new SafariDriver();
//				break;		
//
//			default:
//				System.out.println("  brower name is wrong and browser name is --->"+ browserName);				
//				break;
//				
//			}			
//        	       	
//        
//// take Project url value from Properties file and provide valid key name 
//            driver.get(prop.getProperty("url"));// 
//  //  manage maximize  window
//            driver.manage().window().maximize();
//            // Timeouts
//            driver.manage().timeouts()
//                    .pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGELOADTIMEOUT));
//
//            driver.manage().timeouts()
//                    .implicitlyWait(Duration.ofSeconds(TestUtil.IMPLCITWAItTIMEOUT));
//
//            //wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtil.WEBDRIVERWAIT));
//          //  convert string value to Integer value using  Integer class static method parseInt  
//            wait = new WebDriverWait(driver, 
//           Duration.ofSeconds(Integer.parseInt(prop.getProperty("explicitwait"))));
//            
//            
//            logger.info("Browser launched and URL opened");
//
//        } catch (Exception e) {
//            logger.error("Error during setup: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    // ===================== TEARDOWN =====================
//    @AfterClass
//    public void tearDown() {
//
//        logger.info("========== Test Execution Finished ==========");
//
//        try {
//            if (driver != null) {
//                driver.quit();
//                tlDriver.remove();
//                logger.info("Browser closed successfully");
//            }
//        } catch (Exception e) {
//            logger.error("Error during teardown: " + e.getMessage());
//        }
//    }
//
//    // ===================== GET DRIVER =====================
//    public static WebDriver getDriver() {
//        return tlDriver.get();
//    }
//
//    // ===================== WAIT HELPER =====================
//    public WebDriverWait getWait() {
//        return wait;
//    }
//
//    // ===================== RANDOM DATA =====================
//    public String randomString() {//  purpose=-- generate random string value
//        return RandomStringUtils.randomAlphabetic(6);
//    }
//
//    public String randomNumber() {//  purpose -- generate random number
//        return RandomStringUtils.randomNumeric(4);
//    }
//
//    public String randomAlphaNumeric() {//  purpose -- generate random Alpha nmeric value
//        return RandomStringUtils.randomAlphanumeric(8);
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////package com.vivek.testbase;
////
////import java.time.Duration;
////
////import org.apache.logging.log4j.Logger;
////import org.apache.logging.log4j.LogManager;
////import org.apache.commons.lang3.RandomStringUtils;
////
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.support.ui.WebDriverWait;
////
////import org.testng.annotations.AfterClass;
////import org.testng.annotations.BeforeClass;
////
////import com.vivek.util.TestUtil;
////
////public class BaseClass { // Parent class OR Super class 
////
////    public WebDriver driver;
////    public static WebDriverWait wait;
////    public Logger logger;
////
////    @BeforeClass
////    public void setUp() {
////        logger = LogManager.getLogger(this.getClass());
////
////        driver = new ChromeDriver();
////        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
////        driver.manage().window().maximize();
////        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGELOADTIMEOUT));
////        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLCITWAItTIMEOUT));
////        wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtil.WEBDRIVERWAIT));
////    }
////
////    @AfterClass
////    public void tearDown() {
////        driver.quit();
////    }
////
////    public String randomString() {
////        // Generate random string for test input fields
////        return RandomStringUtils.randomAlphabetic(5);
////    }
////}
////
////
////
////
//////package com.vivek.testbase;
//////
//////import java.time.Duration;
//////import java.util.logging.LogManager;
//////import org.apache.logging.log4j.core.Logger;
//////import org.apache.commons.lang3.RandomStringUtils;
//////import  org.apache.logging.log4j.LogManager;
//////import org.openqa.selenium.WebDriver;
//////import org.openqa.selenium.chrome.ChromeDriver;
//////import org.openqa.selenium.support.ui.WebDriverWait;
//////import org.testng.annotations.AfterClass;
//////import org.testng.annotations.BeforeClass;
//////
//////import com.vivek.util.TestUtil;
//////
//////public class BaseClass {// PArent class OR Super class 
//////
//////	public WebDriver driver;
//////	public static  WebDriverWait wait;
//////	public Logger logger;
//////@BeforeClass
//////public void setUp()
//////{
//////	logger=LogManager.getLogger(this.getClass());
//////	driver= new ChromeDriver();
//////	driver.manage().window().maximize();
//////	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGELOADTIMEOUT));
//////	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLCITWAItTIMEOUT));
//////	wait= new WebDriverWait(driver, Duration.ofSeconds(TestUtil.WEBDRIVERWAIT));
//////}
//////@AfterClass
//////public void tearDonw()
//////{
//////	driver.quit();
//////}
//////
//////public  String randomrString()
//////{
//////	// this method will generate some rnadom string . so it can use inside test case input/editbox field
//////	String generatedString=RandomStringUtils.randomAlphabetic(5);
//////	return generatedString;
//////	
//////}
//////
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////	
//////}
