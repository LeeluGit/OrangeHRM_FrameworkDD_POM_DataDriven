package OrangeHRM.ApplicationPages;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import OrangeHRM.ApplicatoinTransactions.LoginTransactions;
import UtilityPack.Utility;

public class OrangeHRM_LoginPage {
	private LoginTransactions loginTrans;
	public WebDriver driver;
	public ExtentTest test;
	protected static final Logger logger = LogManager.getLogger(OrangeHRM_LoginPage.class);
	
	
	//constructor
	public  OrangeHRM_LoginPage(WebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.loginTrans = new LoginTransactions(driver,test);
		
	}
	public void ValidateURL(String expURL)
	{
		logger.info("--------Entering ValidatingURL method-----------");
		loginTrans.validatePageURL(expURL);
	}
	public void validateTitle(String pageTitle)
	{
		logger.info("--------Entering ValidatingPageTitle method-----------");
		loginTrans.validatePageTitle(pageTitle);
	}
	public void OrangeHRMLink() throws Exception
	{
		logger.info("-----------Entering OrangeHRM method------------");
		driver.findElement(By.xpath(Utility.fetchLocatorValue("HRMLink"))).click();
		Thread.sleep(3000);
		String mainWindow = driver.getWindowHandle();

		for (String handle : driver.getWindowHandles()) {
		    if (!handle.equals(mainWindow)) {
		        driver.switchTo().window(handle);
		        driver.close();   // close child
		    }
		}

		driver.switchTo().window(mainWindow);
	}
	public void enterUsername(String username) throws IOException, InterruptedException
	{
		Thread.sleep(2000);
		logger.info("-----entering to enterUsername method----------");
		
		driver.findElement(By.xpath(Utility.fetchLocatorValue("login_username_id"))).sendKeys(username);
		logger.info("-----------login_username_id Element is located--------------");
	}
	public void enterPassword(String password) throws IOException, InterruptedException
	{
		Thread.sleep(2000);
		logger.info("-----entering to enterPassword method----------");
		driver.findElement(By.xpath(Utility.fetchLocatorValue("login_password_id"))).sendKeys(password);
		logger.info("-----------login_password_id Element is located--------------");
	}
	public void Login() throws IOException, InterruptedException
	{
		logger.info("-----entering to Login method----------");
		
		driver.findElement(By.xpath(Utility.fetchLocatorValue("login_id"))).click();
		
		Thread.sleep(2000);
		logger.info("-----------login_id Element is clicked--------------");
		 if (driver.findElements(By.xpath(Utility.fetchLocatorValue("Error"))).size() > 0) {
		        String error = driver.findElement(By.xpath(Utility.fetchLocatorValue("Error"))).getText();
		        loginTrans.getInvalidLoginMessage(error);
		    } 
		    else {
		    	String Dash = driver.getTitle();
		    	loginTrans.getInvalidLoginMessage(Dash);
		    }
	
		
	}

}
