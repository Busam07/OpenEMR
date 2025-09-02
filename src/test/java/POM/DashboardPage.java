package POM;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class DashboardPage {
	    private WebDriver driver;

	    // Example element after login
	    public By patientsMenu = By.xpath("//div[normalize-space()='Patient']");
	    By newPatientOption = By.xpath("//body/div[@id='mainBox']/nav[@class='navbar navbar-expand-xl navbar-light bg-light py-0']/div[@id='mainMenu']/div[@class='appMenu navbar-nav mr-auto']/div[6]/div[1]/ul[1]/li[1]/div[1]");

	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    public void clickPatient() {
	        driver.findElement(patientsMenu).click();
	    }
	    public boolean isPatientsMenuVisible() {
	        return driver.findElement(patientsMenu).isDisplayed();
	    }
	    public void clickNewPatient() {
	        driver.findElement(newPatientOption).click();
	    }

}
