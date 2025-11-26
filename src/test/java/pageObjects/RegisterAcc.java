package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterAcc extends BasePage {

    // ✅ Constructor (inherits BasePage)
		public RegisterAcc(WebDriver driver) {
        super(driver);
    }

    // =======================
    // 🔹 Web Elements
    // =======================
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement FirstName;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement Lastname;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement Email;

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement Telephone;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement Password;

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement ConfirmPassword;

    @FindBy(xpath = "//input[@value='0']")
    WebElement SuscribeNobtn;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement AgreeClickBox;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement Continuebtn;

    @FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
    WebElement SuccessMsg; // optional: for validation

    // =======================
    // 🔹 Action Methods
    // =======================

    // Enter First Name
    public void FillFirstName(String enterName) {
        FirstName.clear();
        FirstName.sendKeys(enterName);
    }

    // Enter Last Name
    public void FillLatName(String enterLastName) {
        Lastname.clear();
        Lastname.sendKeys(enterLastName);
    }

    // Enter Email
    public void FillEmail(String enterEmail) {
        Email.clear();
        Email.sendKeys(enterEmail);
    }

    // Enter Telephone
    public void FillTelephone(String enterTelephone) {
        Telephone.clear();
        Telephone.sendKeys(enterTelephone);
    }

    // Enter Password
    public void FillPassword(String enterPassword) {
        Password.clear();
        Password.sendKeys(enterPassword);
    }

    // Enter Confirm Password
    public void FillConfPass(String enterConfPass) {
        ConfirmPassword.clear();
        ConfirmPassword.sendKeys(enterConfPass);
    }

    // Click on Subscribe No button
    public void ClickSus_btn() {
        SuscribeNobtn.click();
    }

    // Click on Agree Checkbox
    public void ClickAgreebtn() {
        if (!AgreeClickBox.isSelected()) {
            AgreeClickBox.click();
        }
    }

    // Click Continue Button
    public void ClickContinuebutton() {
        Continuebtn.click();
    }

    // ✅ Optional: Validate if account is created successfully
    public Boolean isAccountCreated() {
        try {
            return SuccessMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}