package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;

import Base.base;
import POM.DashboardPage;
import POM.LoginPage;
import POM.PatientRegistrationPage;

public class ptient_Search extends base {
	
	@Test(priority=4)
	public void patient_details() throws InterruptedException{
    	logger.info("Search patient Test");

		LoginPage lp=new LoginPage(driver); 
		lp.login("admin", "pass");
		PatientRegistrationPage pr=new PatientRegistrationPage(driver);
		DashboardPage db=new DashboardPage(driver) ;
		//Thread.sleep(2000);
		db.clickPatient();
		db.clickNewPatient();
		pr.switchToFormIframe();
		pr.enterFirstName("john");
		pr.enterLastName("doe");
		pr.search();
		pr.switchToMainPage();
		Thread.sleep(2000);
		pr.search_frame();
		System.out.println(driver.getPageSource().contains("John"));
		 Assert.assertTrue(driver.getPageSource().contains("John"));
		 pr.switchToMainPage();

		
	}
	
}
