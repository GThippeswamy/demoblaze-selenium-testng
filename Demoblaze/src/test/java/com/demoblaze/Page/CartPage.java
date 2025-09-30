package com.demoblaze.Page;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CartPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By cart = By.id("cartur");
    By place = By.xpath("//button[normalize-space()='Place Order']");
    By nameBy = By.id("name");
    By Country = By.id("country");
    By City = By.id("city");
    By Creditcard = By.id("card");
    By month = By.id("month");
    By year = By.id("year");
    By purchase = By.xpath("//button[@onclick='purchaseOrder()']");
    By confirmation = By.xpath("//h2[contains(text(),'Thank you for your purchase!')]");

    public void ClickCartBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
        System.out.println("Cart page opened");
    }
    public void PlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(place)).click();
        System.out.println("PlaceOrder clicked");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }


    public void OrderDetails(String name, String contry, String city, String cardNum, String Month, String Year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameBy)).sendKeys(name);
        System.out.println("please enter name");

        wait.until(ExpectedConditions.visibilityOfElementLocated(Country)).sendKeys(contry);
        System.out.println("please enter country");

        wait.until(ExpectedConditions.visibilityOfElementLocated(City)).sendKeys(city);
        System.out.println("please enter city");

        wait.until(ExpectedConditions.visibilityOfElementLocated(Creditcard)).sendKeys(cardNum);
        System.out.println("please enter card number");

        wait.until(ExpectedConditions.visibilityOfElementLocated(month)).sendKeys(Month);
        System.out.println("please enter month");

        wait.until(ExpectedConditions.visibilityOfElementLocated(year)).sendKeys(Year);
        System.out.println("please enter year");
    }


    public void ButtonClick() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(purchase)).click();
        Thread.sleep(5000);
        System.out.println("Purchase clicked");
    }

    public boolean isPurchaseSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmation)).isDisplayed();
        
    }
}
