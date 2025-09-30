package com.demoblaze.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.demoblaze.Base.BaseClass;
import com.demoblaze.Page.CartPage;
import com.demoblaze.Page.ProductPage;

public class CartTest extends BaseClass {

    @Test
    public void process() throws InterruptedException {
        ProductPage productPage = new ProductPage(BaseClass.driver);
        CartPage cartPage = new CartPage(BaseClass.driver);

        productPage.categies();
        productPage.selectProduct();
        productPage.AddToCart();
        productPage.GoToHomePage();
        productPage.FirstProduct();

        cartPage.ClickCartBtn();
        cartPage.PlaceOrder();
        cartPage.OrderDetails("RadhaKrishna", "India", "Ananthapur", "12345678", "June", "2024");
        cartPage.ButtonClick();

        Assert.assertTrue(cartPage.isPurchaseSuccess(), "❌ Purchase not successful!");
        System.out.println("✅ Purchase successful!");
    }
}
