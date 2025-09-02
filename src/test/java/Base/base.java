package Base;

	import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import io.github.bonigarcia.wdm.WebDriverManager;
import tests.PatientRegistrationTest;

import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

	public class base {
	    protected WebDriver driver;
	    public static final Logger logger = LogManager.getLogger(PatientRegistrationTest.class);

	    @BeforeMethod
	    public void setUp() {
	     
	    	WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("http://localhost:8080/interface/login/login.php?site=default");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));// HospitalRun URL
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	

}
