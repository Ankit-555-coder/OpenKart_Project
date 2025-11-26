package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountpage extends BasePage {
	public MyAccountpage(WebDriver driver) {
		super(driver);
		
	}

//Elements

@FindBy(xpath="//h2[normalize-space()='My Account']") 
WebElement MyaccDisplay;


@FindBy(xpath="//i[@class='fa fa-user']") 
WebElement Myaccount;

@FindBy(xpath="(//a[text()='Logout' and contains(@href,'logout')])[1]")
WebElement Logout;


@FindBy(xpath="//a[normalize-space()='Continue']")
WebElement Continuebtn;


//Action Methods
public boolean VerifyLogin() {
	try{
		
		return MyaccDisplay.isDisplayed();
	}catch(Exception e){
		return false;
	}
}

public void resetLogin() {
	Myaccount.click();
	Logout.click();
	Continuebtn.click();
}
}
