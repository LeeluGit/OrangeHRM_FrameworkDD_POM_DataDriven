package OrangeHRM_TestCases;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import BasePack.BaseClass;
import DataGenerrator.DataGenerator;
import OrangeHRM.ApplicationPages.OrangeHRM_LoginPage;

public class TC_001_LoginTestCase extends BaseClass
{
	@Test(dataProvider="Excel",dataProviderClass=DataGenerator.class)
	public void login_OrangeHRM(String uname, String pass) throws Exception
	{
		ExtentTest test = extent.createTest("Login Test - " + uname);
		OrangeHRM_LoginPage login = new OrangeHRM_LoginPage(driver,test);
		
		//test = extent.createTest("Login Test");
	    
	    
	    login.ValidateURL("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	    login.validateTitle("OrangeHRM - New Level of HR Management");
	    login.OrangeHRMLink();
		login.enterUsername(uname);
		login.enterPassword(pass);
		login.Login();
	}
	
	
	
}
