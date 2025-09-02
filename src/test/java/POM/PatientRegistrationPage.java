package POM;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

	public class PatientRegistrationPage {
	    WebDriver driver;

	    By formHeader = By.name("pat");
	    By firstName = By.id("form_fname");
	    By lastName = By.id("form_lname");
	    By dob = By.id("form_DOB");
	    By genderDropdown = By.id("form_sex");
	    By submitBtn = By.id("create");
	    By search = By.id("search");
	    By f_new= By.id("modalframe");
	    
	    //Actions   
	    

	    public PatientRegistrationPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void switchToFormIframe() {
	        driver.switchTo().frame(driver.findElement(formHeader));
	    }
	    // Method to switch back to main page
	    public void switchToMainPage() {
	        driver.switchTo().defaultContent();
	    }
	    public void isFormVisible() throws InterruptedException {
	        switchToFormIframe();   // enter iframe first
	        Thread.sleep(2000);
	        System.out.println(driver.getTitle());
	        //boolean visible = driver.findElement(formHeader).isDisplayed();
	        switchToMainPage();     // return to main page after checking
	        //return isFormVisible();
	    }
	    public void enterFirstName(String fName) {
	        driver.findElement(firstName).clear();
	        driver.findElement(firstName).sendKeys(fName);
	    }

	    public void enterLastName(String lName) {
	        driver.findElement(lastName).clear();
	        driver.findElement(lastName).sendKeys(lName);
	    }

	    public void enterDOB(String date) {
	        driver.findElement(dob).clear();
	        driver.findElement(dob).sendKeys(date);
	    }

	    public void selectGender(String gender) {
	    	WebElement dropdown = driver.findElement(genderDropdown);
	        Select sel=new Select(dropdown);
	        sel.selectByVisibleText(gender);
	    }

	    public void create() {
	        driver.findElement(submitBtn).click();
	    }
	    public void search() {
	    	driver.findElement(By.id("search")).click();
	    }
	    public void search_frame() {
	    	driver.switchTo().frame(driver.findElement(f_new));
	    }
	    
}
