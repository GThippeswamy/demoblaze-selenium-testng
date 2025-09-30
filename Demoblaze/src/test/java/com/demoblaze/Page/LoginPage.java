package com.demoblaze.Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By loginBtn = By.xpath("//a[@class='nav-link' and @id='login2']"); 
    By userName = By.id("loginusername");
    By passWord = By.id("loginpassword");
    By LoginBtn = By.xpath("//button[@onclick='logIn()']");

    public void ClickLogin() throws InterruptedException {
        driver.findElement(loginBtn).click();
        System.out.println("Login Button Clicked");
        Thread.sleep(5000);
    }

    public void UserNameEnter(String name) {
        driver.findElement(userName).sendKeys(name);
        System.out.println("Enter username");
    }

    public void EnterPassword(String password) {
        driver.findElement(passWord).sendKeys(password);
        System.out.println("Enter password");
    }

    public void LoginButton() throws InterruptedException {
        driver.findElement(LoginBtn).click();
        Thread.sleep(5000);
        System.out.println("Clicked login button");
    }
}
