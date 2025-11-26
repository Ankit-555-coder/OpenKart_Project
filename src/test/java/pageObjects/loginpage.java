package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginpage extends BasePage {
	public loginpage(WebDriver driver){
		super(driver);
	}

	//Elements
	@FindBy(css="#input-email")
	WebElement Emailinput;
	@FindBy(css="#input-password")
	WebElement Passwordinput;
	@FindBy(css="input[value='Login']") 
	WebElement ClickLogin;	



	//Action Methods
	public void SendEmail(String EnterEmail) {
		Emailinput.sendKeys(EnterEmail);
	}

	public void SendPass(String EnterPass) {
		Passwordinput.sendKeys(EnterPass);
	}

	public void ClickLogin() {
		ClickLogin.click();
	}
}
