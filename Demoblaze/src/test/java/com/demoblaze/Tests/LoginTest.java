package com.demoblaze.Tests;

import org.testng.annotations.Test;

import com.demoblaze.Base.BaseClass;
import com.demoblaze.Page.LoginPage;

public class LoginTest extends BaseClass {
	
	@Test
	public void process() throws InterruptedException {
		LoginPage loginPage=new LoginPage(BaseClass.driver);
		loginPage.ClickLogin();
		loginPage.UserNameEnter("RadhaKrishna");
		loginPage.EnterPassword("Radha&&krishna");
		loginPage.LoginButton();
	}
	

}
