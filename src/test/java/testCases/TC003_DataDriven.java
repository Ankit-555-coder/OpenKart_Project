package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountpage;
import pageObjects.loginpage;
import testBase.BaseClass;
import utilities.dataproviders;



public class TC003_DataDriven extends BaseClass {
	
	
	@Test(dataProvider="Logindata",dataProviderClass=dataproviders.class,groups="datadriven")//extra parameter if dataprovider is in different class and package
	void loggingin(String email,String pass,String validity) {
		try {
			HomePage pg = new HomePage(driver);
			logger.info("************Starting TC003***********");
			pg.ClickMyAcc();
			pg.ClickLogin();
			
			logger.info("************Enter login page Details***********");
			loginpage lg = new loginpage(driver);
			lg.SendEmail(email);
			lg.SendPass(pass);
			lg.ClickLogin();
			logger.info("************Details successfully entered***********");
			
			/*
			 * DATA IS VALID -- Login successful--TEST PASSED 
			 * DATA IS VALID -- Login unsuccessful--TEST FAILED
			 * Data is invalid --Login successful -- TEST PASSED
			 * Data is invalid -- Login unsuccessful-- TEST FAILED
			 */
			MyAccountpage mac = new MyAccountpage(driver);
			boolean Loginstat=mac.VerifyLogin();
			if(validity.equalsIgnoreCase("Val")&& Loginstat==true) {
				logger.info("✅ Valid user logged in: " + email);
				mac.resetLogin();
				Assert.assertTrue(true);
				
			}else if(validity.equalsIgnoreCase("Val")&& Loginstat==false) {
				logger.error("❌ Valid user not logged in: " + email);
				Assert.fail("Login failed for valid user: " + email);
			}else if(validity.equalsIgnoreCase("NVal")&& Loginstat==true) {
				logger.error("❌ Invalid user logged in: " + email);
				mac.resetLogin();
				Assert.fail("Login failed for valid user: " + email);
				
			} else if(validity.equalsIgnoreCase("NVal")&& Loginstat==false) {
				logger.info("❌ Invalid user not loggedin: " + email);
				Assert.assertTrue(true);
			}
		} catch(Exception e) {
			Assert.fail();
		}
		
	}
}
