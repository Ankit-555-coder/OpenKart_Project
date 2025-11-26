package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountpage;
import pageObjects.loginpage;
import testBase.BaseClass;

public class TC02_LoginTest extends BaseClass {

	@Test(groups={"sanity","master"})
	public void LoginTest() {
		
		try {
			HomePage pg = new HomePage(driver);
			logger.info("************Starting TC002***********");
			pg.ClickMyAcc();
			pg.ClickLogin();
			
			logger.info("************Enter login page Details***********");
			loginpage lg = new loginpage(driver);
			lg.SendEmail("Ankitkumar123426@gmail.com");
			lg.SendPass("Ankit@2000");
			lg.ClickLogin();
			logger.info("************Details successfully entered***********");
			MyAccountpage mac = new MyAccountpage(driver);
			if (mac.VerifyLogin()) {
				Assert.assertTrue(true);
				logger.info("************Login successfully Verified***********");
			}else {
				throw new Exception("Account not created");
			}
		} catch(Exception e) {
			logger.error(e.getMessage());
			Assert.fail();
		}
		
		
	}

}
