package com.vivek.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// Page Object using PageFactory
public class LoginPage2 {

    WebDriver driver;

    // Constructor
    public LoginPage2(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators (FIXED)
    @FindBy(name = "username")
    WebElement txt_username;

    @FindBy(name = "password")
    WebElement txt_password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement btn_login;

    @FindBy(tagName = "a")
    List<WebElement> links;

    // Actions
    public void setUserName(String user) {
        txt_username.sendKeys(user);
    }

    public void setPassword(String pwd) {
        txt_password.sendKeys(pwd);
    }

    public void clickLogin() {
        btn_login.click();
    }
}













//package com.vivek.pages;
//
//import java.util.List;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
////  With using  pageFactory
//public class LoginPage2 {
//private WebDriver webDriver;
//public WebDriver  driver;//  Global variable 
//	
//// Step 1  Create Cosntrcutor 
//public LoginPage2(WebDriver driver) {
//	this.driver=driver;
//	PageFactory.initElements(driver, this);// using PageFactory
//}
////Step 2  Create locators OR Web Elements OR Object Repository 
////WebElement userTxt=driver.findElement(By.xpath(""));
////By fieldType_fildname_locator =   By.locatorName("");
//@FindBy(xpath ="//input[@id='placeholder']")  
//WebElement txt_username;
//
//@FindBy(xpath ="//input[@placeholder=\\\"Password\\\"]")  
//WebElement txt_password;
//
//@FindBy(xpath ="//button[normalize-space()=\"Login\"]")  
//WebElement  btn_login;
//
//@FindBy(tagName = "a")
// List <WebElement>  links;
//
////By txt_username_xpath=	By.xpath("//input[@id='placeholder']");
////By txt_password_xpath=	By.xpath("//input[@placeholder=\"Password\"]");
////By btn_login_xpath=	By.xpath("//button[normalize-space()=\"Login\"]");
//
//// Step 3   Create each Action cross. methods
//public void setUserName(String user)
//{
//	txt_username.sendKeys(user);
//}
//
//public void setPassword(String pwd)
//{
//	txt_password.sendKeys(pwd);
//}
//
//public void clickLogin()
//{
//	btn_login.click();
//}
//
//
//
////public void setUserName(String user)
////{
////	driver.findElement(txt_username_xpath).sendKeys(user);
////}
////
////public void setPassword(String pwd)
////{
////	driver.findElement(txt_password_xpath).sendKeys(pwd);
////}
////
////public void clickLogin()
////{
////	driver.findElement(btn_login_xpath).click();
////}
//	
//	
//	
//	
//	
//	
//	
//	
//	
//}
