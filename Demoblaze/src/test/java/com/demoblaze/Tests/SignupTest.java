package com.demoblaze.Tests;



import org.testng.annotations.Test;

import com.demoblaze.Base.BaseClass;
import com.demoblaze.Page.SignupPage;

public class SignupTest extends BaseClass {

	@Test
	public void process() throws InterruptedException {
		SignupPage sign= new SignupPage(BaseClass.driver);
		sign.ClickSignup();
		sign.EnterName("RadhaKrishna");
		sign.EnterPassword("Radha&&krishna");
		sign.SignupButton();
		
	}
}
