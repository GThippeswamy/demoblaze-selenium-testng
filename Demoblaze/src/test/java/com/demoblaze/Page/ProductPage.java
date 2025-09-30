package com.demoblaze.Page;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class ProductPage {
    public WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By firstProduct = By.xpath("//a[normalize-space()='Sony xperia z5']");
    By Phones = By.xpath("//div[@id='contcont']//a[2]");
    By product = By.xpath("//a[normalize-space()='Samsung galaxy s6']");
    By addToCart = By.xpath("//a[normalize-space()='Add to cart']");
    By home = By.xpath("//li[@class='nav-item active']//a[@class='nav-link']");
    By atc = By.xpath("//a[@class='btn btn-success btn-lg']");

    public void categies() {
        wait.until(ExpectedConditions.elementToBeClickable(Phones)).click();
        System.out.println("Selected category: Phones");
    }

    public void selectProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(product)).click();
        System.out.println("Selected product: Samsung Galaxy S6");
    }

    public void AddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
        handleAlert();
    }

    public void GoToHomePage() {
        driver.findElement(home).click();
        System.out.println("Navigated to Home Page");
    }

    public void FirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        System.out.println("First product clicked");
        wait.until(ExpectedConditions.elementToBeClickable(atc)).click();
        handleAlert();
    }

    private void handleAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert: " + alert.getText());
        alert.accept();
    }
}
