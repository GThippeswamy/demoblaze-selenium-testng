package com.demoblaze.Page;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.util.Assert;

public class SignupPage {
	public WebDriver driver;
	public WebDriverWait wait;
	
	
    public SignupPage(WebDriver driver) {
    	this .driver=driver;
    	wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	
    }
    
    By signup=By.id("signin2");
    By username=By.id("sign-username");
    By password=By.id("sign-password");
    By SignBtn = By.xpath("//button[text()='Sign up']"); 
  

    
    
    public void ClickSignup() throws InterruptedException {
    	
    	wait.until(ExpectedConditions.elementToBeClickable(signup)).click();
    	Thread.sleep(5000);
    	System.out.println("yes click signup Button");
    	
    }
    public void EnterName(String name) {
    
    	driver.findElement(username).sendKeys(name);
    	
    	System.out.println("enter name");
    }
    public void EnterPassword(String pass){
    	driver.findElement(password).sendKeys(pass);
    	
    	System.out.println("enterPassword");
    }
    
    public void SignupButton() throws InterruptedException {
    	driver.findElement(SignBtn).click();
    	Thread.sleep(5000);
    	System.out.println("Signup Button clicked");
    	
    	 
	}
 
    
}
