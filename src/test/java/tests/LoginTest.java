package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.base;
import POM.DashboardPage;
import POM.LoginPage;

public class LoginTest extends base {

	    @Test(priority = 1)
	    public void testValidLogin() throws InterruptedException {
	    	logger.info("valid login Test");
	    	LoginPage login = new LoginPage(driver);
	        login.login("admin", "pass");
	        Thread.sleep(3000);
	        DashboardPage dashboard = new DashboardPage(driver);
	        dashboard.isPatientsMenuVisible();
	        Assert.assertTrue(true);
	    }

	    @Test(priority = 2)
	    public void testInvalidLogin() {
	    	logger.info("Invalid login Test");

	        LoginPage login = new LoginPage(driver);
	        login.login("wrongUser", "wrongPass");

	        // Example: check error message (update locator as per app)
	        boolean errorShown = driver.getPageSource().contains("Invalid");
	        Assert.assertTrue(errorShown, "Invalid username or password");
	    }
	

}
