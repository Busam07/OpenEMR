package POM;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class LoginPage {
	    private WebDriver driver;

	    // Locators
	    private By username = By.id("authUser");
	    private By password = By.id("clearPass");
	    private By loginBtn = By.xpath("//button[@id='login-button']");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void login(String user, String pass) {
	        driver.findElement(username).sendKeys(user);
	        driver.findElement(password).sendKeys(pass);
	        driver.findElement(loginBtn).click();
	   }
	
}
