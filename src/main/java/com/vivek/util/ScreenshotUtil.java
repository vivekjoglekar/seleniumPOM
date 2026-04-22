package com.vivek.util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

    public static String capture(String testName, WebDriver driver) {

        // Step 1: Create timestamp
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Step 2: Folder path
        String dir = System.getProperty("user.dir") + "/Screenshots/";
        new File(dir).mkdirs();

        // Step 3: File name with prefix Vivek
        String fileName = "Vivek_" + testName + "_" + time + ".png";

        String fullPath = dir + fileName;

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File(fullPath);
            FileUtils.copyFile(src, dest);

        } catch (Exception e) {
            throw new RuntimeException("Screenshot failed: " + fullPath, e);
        }

        //  Step 4: RETURN RELATIVE PATH (VERY IMPORTANT)
        return "./Screenshots/" + fileName;
    }
}















//
//public class ScreenshotUtil {
//public static String capture(String testName, WebDriver driver)
//{
//    String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//    String dir = System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator;
//    new File(dir).mkdirs();
//
//    String path = dir + testName + "_" + time + ".png";
//
//    try {
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        File src = ts.getScreenshotAs(OutputType.FILE);
//        FileUtils.copyFile(src, new File(path));
//    } catch (IOException | WebDriverException e) {
//        throw new RuntimeException("Screenshot failed: " + path, e);
//    }
//
//    return path;
//}
//
//
//
//}
//









//public class ScreenshotUtil {
//
//	
//	public static  String capture(String testName)
//	{
//		// SimpleDateFormat() constrcutor fromat datetime
//		//format() method convert date format to String value
//		String time=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//		String dir=System.getProperty("user.dir")+"/Screenshots/";
//		new File(dir).mkdir();//  Ensure fodler exists
//		String path=dir+testName+"_"+time+".png";
//		
//		try {
//			TakesScreenshot ts=(TakesScreenshot) BaseClass.driver;
//			File src=ts.getScreenshotAs(OutputType.FILE);
//			FileUtils.copyFile(src, new File(path));
//		} catch (WebDriverException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		return path;
//	}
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
	

