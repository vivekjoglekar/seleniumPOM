package com.vivek.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//  without pageFactory
public class LoginPage1 {
private WebDriver webDriver;
public WebDriver  driver;//  Global variable 
	
// Step 1  Create Cosntrcutor 
public LoginPage1(WebDriver driver) {
	this.driver=driver;
}
//Step 2  Create locators OR Web Elements OR Object Repository 
//WebElement userTxt=driver.findElement(By.xpath(""));
//By fieldType_fildname_locator =   By.locatorName("");
By txt_username_xpath=	By.xpath("//input[@id='placeholder']");
By txt_password_xpath=	By.xpath("//input[@placeholder=\"Password\"]");
By btn_login_xpath=	By.xpath("//button[normalize-space()=\"Login\"]");

// Step 3   Create each Action cross. methods
public void setUserName(String user)
{
	driver.findElement(txt_username_xpath).sendKeys(user);
}

public void setPassword(String pwd)
{
	driver.findElement(txt_password_xpath).sendKeys(pwd);
}

public void clickLogin()
{
	driver.findElement(btn_login_xpath).click();
}
	
	
	
	
	
	
	
	
	
}
