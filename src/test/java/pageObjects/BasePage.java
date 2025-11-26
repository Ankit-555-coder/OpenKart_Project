package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


//Initiliazing driver so we can use it Everytime in all page object model
public class BasePage {
	WebDriver driver;
	
	public BasePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}	
}
