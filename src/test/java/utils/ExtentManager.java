package utils;

	import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

	public class ExtentManager {
	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	            //String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
	        	String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	        	String reportPath = "C:\\workspace\\java2024\\openEMR\\test-output\\ExtentReport"+ timeStamp +".html";
	        	ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
	            reporter.config().setReportName("Automation Test Report");
	            reporter.config().setDocumentTitle("Test Execution Report");
	            reporter.config().setTheme(Theme.DARK);
	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Busam Venkata Sai Srinivas");
	            extent.setSystemInfo("Environment", "QA");
	        }
	        return extent;
	    }
	}

