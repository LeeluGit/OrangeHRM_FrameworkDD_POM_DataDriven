package BasePack;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import UtilityPack.Utility;

public class BaseClass {

		public static WebDriver driver;
		protected static final Logger logger = LogManager.getLogger(BaseClass.class);
		protected static ExtentReports extent;
		public static ExtentTest test;


		@BeforeMethod
		public void LanuchWebDriver() throws IOException, InterruptedException
		{
			
			if(Utility.fetchPropertyValue("BrowserName").toString().equalsIgnoreCase("chrome"))
			{
				System.setProperty("webdriver.chrome.driver", "D:\\Eclipse_Java\\OrangeHRM_FrameworkDD_POM_DataDriven\\Drivers\\chromedriver.exe");
				driver = new ChromeDriver();
				
				logger.info("-----------Chrome Driver Launched Successfully---------");
				
			}
			else if(Utility.fetchPropertyValue("BrowserName").toString().equalsIgnoreCase("Edge"))
			{
				System.setProperty("webdriver.edge.driver", "./Drivers/msedgedriver.exe");
				driver = new EdgeDriver();
				
				logger.info("-----------Edge Driver Launched Successfully---------");
				
			}
			driver.get(Utility.fetchPropertyValue("ApplicationURL").toString());
			Thread.sleep(2000);
			
		}
		
		@AfterMethod
		public void CloseWebDriver()
		{
			driver.quit();
			logger.info("-----------Driver Closed Successfully---------");
			//test.log(Status.PASS,"Driver Closed Successfully");
		}
		
		@BeforeSuite
	    public void setupExtentReport() {
	        ExtentSparkReporter spark = new ExtentSparkReporter("Reports/ExtentReport.html");
	        extent = new ExtentReports();
	        extent.attachReporter(spark);
	    }

	    @AfterSuite
	    public void flushExtentReport() {
	        extent.flush();
	    } 

}
