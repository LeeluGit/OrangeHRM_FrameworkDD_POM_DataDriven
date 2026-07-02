package OrangeHRM.ApplicatoinTransactions;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import UtilityPack.Utility;




public class LoginTransactions
{
	
	public LoginTransactions(WebDriver driver,ExtentTest test) {
		this.driver = driver;
		this.test = test;
		
	}
	
	 private WebDriver driver;
	 public ExtentTest test;
	protected static final Logger logger = LogManager.getLogger(LoginTransactions.class);
	
	

	
	public void validatePageURL(String expURL)
	{
		logger.info("--------PageURL Validating---------");
		
		if (driver.getCurrentUrl().equalsIgnoreCase(expURL)) {
            test.log(Status.PASS, "Page URL validated successfully");
        } else {
            test.log(Status.FAIL, "Page URL validation failed");
        }
	}
	public void validatePageTitle(String pageTitle)
	{
		logger.info("----Page Title Validating------");
		if (driver.getTitle().equalsIgnoreCase(pageTitle)) {
            test.log(Status.PASS, "Page URL validated successfully");
        } else {
            test.log(Status.FAIL, "Page URL validation failed");
        }
	}
	public void getInvalidLoginMessage(String status)
	{
		 if (status.equalsIgnoreCase("Invalid Login")) {
		        test.log(Status.PASS, "Invalid Login Credentials");
		    } 
		    else if (status.equalsIgnoreCase("OrangeHRM")) {
		        test.log(Status.PASS, "User Login Success");
		    }
	}
	
}
