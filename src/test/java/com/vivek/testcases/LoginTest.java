package com.vivek.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.vivek.pages.LoginPage2;
import com.vivek.testbase.BaseClass;
import com.vivek.util.ExtentReportUtil;

public class LoginTest extends BaseClass {

    LoginPage2 lp;

    @Test
    public void logintest_01() {

        logger.info("Login test started");
        ExtentReportUtil.info("Step 1: Login test started");

        // Create Page Object
        lp = new LoginPage2(driver);
        ExtentReportUtil.info("Step 2: LoginPage object created");

        // Wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // Enter Username
        lp.setUserName("Admin");
        ExtentReportUtil.info("Step 3: Username entered");

        // Enter Password
        lp.setPassword("admin123");
        ExtentReportUtil.info("Step 4: Password entered");

        // Click Login
        lp.clickLogin();
        ExtentReportUtil.info("Step 5: Clicked Login button");

        // Wait for title
        wait.until(ExpectedConditions.titleContains("OrangeHRM"));

        String actualTitle = driver.getTitle();
        ExtentReportUtil.info("Step 6: Page title is -> " + actualTitle);

        // VALIDATION WITH REPORT LOGGING
        try {
            Assert.assertEquals(actualTitle, "OrangeHRM1", "Title is not matching");

            ExtentReportUtil.pass("Login Test Passed");

        } catch (AssertionError e) {

            ExtentReportUtil.fail("Login Test Failed");

            // Optional: Screenshot
            String path = com.vivek.util.ScreenshotUtil.capture("LoginTest", driver);
            ExtentReportUtil.addScreenshots(path);

            throw e; // important to mark test as failed
        }

        logger.info("Login test completed");
    }
}

























//package com.vivek.testcases;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import com.vivek.pages.LoginPage2;
//import com.vivek.testbase.BaseClass;
//
//public class LoginTest extends BaseClass {
//
//    LoginPage2 lp;
//
//    @Test
//    public void logintest_01() {
//
//        logger.info("Step 1: Login test case is started");
//
//        // Create Page Object
//        logger.info("Step 2: Creating LoginPage object");
//        lp = new LoginPage2(driver);
//
//        // Apply Explicit Wait
//         wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        // Wait for username field (VERY IMPORTANT FIX)
//        logger.info("Waiting for username field");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//
//        // Enter Username
//        logger.info("Step 3: Entering username");
//        lp.setUserName("Admin");
//
//        // Enter Password
//        logger.info("Step 4: Entering password");
//        lp.setPassword("admin123");
//
//        // Click Login
//        logger.info("Step 5: Clicking login button");
//        lp.clickLogin();
//
//        // Wait for dashboard / title
//        logger.info("Waiting for page title");
//        wait.until(ExpectedConditions.titleContains("OrangeHRM"));
//
//        // Capture title
//        logger.info("Step 6: Capturing page title");
//        String actualTitle = driver.getTitle();
//        System.out.println("Actual Page Title ---> " + actualTitle);
//
//        // Assertion
//        logger.info("Step 7: Validating title");
//        Assert.assertEquals(actualTitle, "OrangeHRM1", "Title is not matching");
//
//        logger.info("Step 8: Login test case ended");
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
////package com.vivek.testcases;
////
////import org.testng.Assert;
////import org.testng.annotations.Test;
////
////import com.vivek.pages.LoginPage1;
////import com.vivek.pages.LoginPage2;
////import com.vivek.testbase.BaseClass;
////
////public class LoginTest extends BaseClass {
////
////    LoginPage2 lp;
////
////    @Test // Test case
////    public void logintest_01() {
////
////        // Step 1: Start test execution and log the beginning
////        logger.info("Step 1: Login test case is started");
////
////        // Step 2: Create object of LoginPage (Page Object Model)
////        // Logic: We pass driver so this page can interact with browser elements
////        logger.info("Step 2: Creating LoginPage object");
////        lp = new LoginPage2(driver);
////
////        // Step 3: Enter username in username field
////        // Logic: Sending test data to input field
////        logger.info("Step 3: Entering username");
////        lp.setUserName("Admin"); // (Fixed typo from Admmin)
////
////        // Step 4: Enter password in password field
////        // Logic: Provide valid password for login
////        logger.info("Step 4: Entering password");
////        lp.setPassword("admin123");
////
////        // Step 5: Click on Login button
////        // Logic: Submit login form
////        logger.info("Step 5: Clicking on Login button");
////        lp.clickLogin();
////
////        // Step 6: Capture actual page title after login
////        // Logic: Validate successful login using page title
////        logger.info("Step 6: Capturing page title");
////        String actualPageTitle = driver.getTitle();
////        System.out.println("Actual Page title ---> " + actualPageTitle);
////
////        // Step 7: Validate expected vs actual result
////        // Logic: Assertion ensures test passes only if titles match
////        logger.info("Step 7: Validating page title");
////        Assert.assertEquals(actualPageTitle, "OrangeHRM", "Title is not matching");
////
////        // Step 8: End of test case
////        logger.info("Step 8: Login test case is ended");
////    }
////}
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
//////package com.vivek.testcases;
//////
//////import java.time.Duration;
//////
//////import org.openqa.selenium.WebDriver;
//////import org.openqa.selenium.chrome.ChromeDriver;
//////import org.openqa.selenium.support.ui.WebDriverWait;
//////import org.testng.Assert;
//////import org.testng.annotations.AfterClass;
//////import org.testng.annotations.BeforeClass;
//////import org.testng.annotations.Test;
//////
//////import com.vivek.pages.LoginPage1;
//////import com.vivek.testbase.BaseClass;
//////import com.vivek.util.TestUtil;
//////
//////public class LoginTest  extends BaseClass {
//////	LoginPage1 lp;	
//////	@Test // Test cases 
//////	public void logintest_01()
//////	{
//////		logger.info(" Login test case is started ");
//////		 lp= new LoginPage1(driver);
//////		lp.setUserName("Admmin");
//////		lp.setPassword("admin123");
//////		lp.clickLogin();
//////		String actualpageTitle=driver.getTitle();
//////		System.out.println(" Actual Page title --->"+actualpageTitle);
//////		Assert.assertEquals(actualpageTitle, "OrangeHRM","title is not match");
//////		logger.info(" Login tets case is ended ");
//////	}
//////	
//////	
//////	
//////	
//////}
