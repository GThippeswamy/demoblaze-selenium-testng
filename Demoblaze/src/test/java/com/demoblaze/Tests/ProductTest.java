package com.demoblaze.Tests;

import org.testng.annotations.Test;

import com.demoblaze.Base.BaseClass;
import com.demoblaze.Page.ProductPage;

public class ProductTest extends BaseClass {

	
	@Test
	public void process() {
		ProductPage productPage=new ProductPage(BaseClass.driver);
		productPage.categies();
		productPage.selectProduct();
		productPage.AddToCart();
		productPage.GoToHomePage();
		productPage.FirstProduct();
	}
}
