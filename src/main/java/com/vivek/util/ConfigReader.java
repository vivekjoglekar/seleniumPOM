package com.vivek.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	public static Properties getProperties() {

	    System.out.println(System.getProperty("user.dir"));

	    Properties prop = new Properties();

	    try {
	        FileInputStream fis = new FileInputStream(
	            System.getProperty("user.dir") + 
	            "\\src\\test\\resources\\com\\vivek\\properties\\config.properties"
	        );

	       
	        prop.load(fis);

	    } catch (FileNotFoundException e) {
	        throw new RuntimeException("Config file missing");
	    } catch (IOException e) {
	        throw new RuntimeException("Unable to load config file");
	    }

	    return prop;
	}
	
	
	
	
//public static Properties getProperties()
//{
//	System.out.println(System.getProperty("user.dir"));//  return existing Maven Project location
//	// Step 1 create Object of Properties  class to intrecut file type
//	Properties prop= new Properties();
//	
//	// Step 2 use FileInputStream  class  read data from properties file 
//	try {
//FileInputStream fis= new FileInputStream
//(System.getProperty("user.dir")+"\\src\\test\\resources\\com\\vivek\\properties\\config.properties");
//	
//	} catch (FileNotFoundException e) {
//		// throw keyword for custmose exception message 
//		//e.printStackTrace();
//		throw new RuntimeException("Config file missing");
//	}
//	return prop;	
//	
//}
//	
	
	
	
	
	
}
