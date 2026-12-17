package com.sel;

import java.io.IOException;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginDetails;

public class LoginTests extends BaseClass{
        
	
	@Test
	public void Execution() throws IOException {
		LoginDetails ld = new LoginDetails(driver);
		ld.getTitles();
		ld.windowHandles();
		ld.getURL1();
		ld.Details("student", "Password123");
		ld.gettexts();
		ld.getScreenshot();
		
	}
	
}
