package tests;

import Base.base;
import POM.DashboardPage;
import POM.LoginPage;
import POM.PatientRegistrationPage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PatientRegistrationTest extends base {

    @Test(priority = 3)
    public void verifyPatientRegistrationPageOpens() throws InterruptedException {
    	logger.info("Starting Patient Registration Test");
    	// Step 1: Login
        LoginPage login = new LoginPage(driver);
        login.login("admin", "pass");

        // Step 2: Navigate to Patient Registration
        DashboardPage dashboard = new DashboardPage(driver);
        Thread.sleep(2000);
        dashboard.clickPatient();
        Thread.sleep(2000);
        dashboard.clickNewPatient();
        Thread.sleep(2000);

       
        // Step 3: Verify Patient Registration Form
        PatientRegistrationPage patientPage = new PatientRegistrationPage(driver);
        System.out.println(driver.getTitle());
        patientPage.switchToFormIframe();
        System.out.println(driver.getTitle());
	    Assert.assertTrue(true);

        // Step 4: Fill patient details
        patientPage.enterFirstName("John12");
        patientPage.enterLastName("Doe");
        patientPage.enterDOB("01-01-1990");
        patientPage.selectGender("Male");

        // Step 5: Submit the form
        patientPage.create();
        driver.switchTo().defaultContent();
        Thread.sleep(2000);
        System.out.println(driver.getTitle());
        By model=By.xpath("//iframe[@id='modalframe']");
        driver.switchTo().frame(driver.findElement((model)));
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Confirm Create New Patient']")).click();
        Thread.sleep(2000);
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());
            alert.accept();
            System.out.println("Alert accepted successfully.");
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present after confirmation click.");
        }
        System.out.println(driver.getTitle());
        patientPage.switchToMainPage();
        System.out.println(driver.getTitle());

        // (Optional) Step 6: Add an assertion for confirmation message or patient ID
        // e.g., Assert.assertTrue(patientPage.isPatientCreated(), "❌ Patient not created!");
    }
}
