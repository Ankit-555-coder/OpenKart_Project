package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterAcc;
import testBase.BaseClass;

public class TC01_AccRegistrationTest extends BaseClass {

	@Test(groups={"regression","master"})
	public void Verify_Account_Registration() {
		logger.info("***********Starting TC001_AccountRegistrationTest   *************");
		
		try {
			
				HomePage pg = new HomePage(driver);
				RegisterAcc rg = new RegisterAcc(driver);
				logger.info("***********Clicking on Myaaccount button   *************");
				pg.ClickMyAcc();
				logger.info("***********Click on Register*************");
				pg.ClickRegister();
				String pass = PassGen();
				
				logger.info("***********Filling the Details*************");
				rg.FillFirstName(RandomString());
				rg.FillLatName(RandomString());
				rg.FillEmail(pass+"@gmail.com");
				rg.FillTelephone(RandomTelephone());
				rg.FillPassword(pass);
				rg.FillConfPass(pass);
				logger.info("***********Click on Suscribe btn*************");
				rg.ClickSus_btn();
				logger.info("***********Click on agree btn*************");
				rg.ClickAgreebtn();
				logger.info("***********Click on continue btn*************");
				rg.ClickContinuebutton();
				logger.info("***********Checking the Validation*************");
				//catch block will only execute if there is Exception and Assert.fail() is AssertException not exception so you use either throw exception or use Throwable obj
				if (rg.isAccountCreated()) {
					Assert.assertEquals(true, true);
//					System.out.println(pass+"@gmail.com");
//					System.out.println(pass);
				} else {
					throw new Exception("Account not created");
				}
			
			
		//	Assert.assertTrue(rg.isAccountCreated());
		}
		catch (Exception e)	{
			logger.error("Test Failed");
			logger.debug("Debug log...");
			Assert.fail();
		}
		logger.info("***********Test Case 001 Completed*************");
	}
}
