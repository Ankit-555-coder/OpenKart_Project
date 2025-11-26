package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver){
		super(driver);
	}
	
@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/i")
WebElement MyAccbtn;

@FindBy(xpath="//a[text()='Register']")
WebElement Registerbtn;

@FindBy(xpath="//a[normalize-space()='Login']")
WebElement Loginbtn;

//Methods
public void ClickMyAcc() {
	MyAccbtn.click();
}

public void ClickRegister() {
	Registerbtn.click();
}

public void ClickLogin() {
	Loginbtn.click();
}

}
