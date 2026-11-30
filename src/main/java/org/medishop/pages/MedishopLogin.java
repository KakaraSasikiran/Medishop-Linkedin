package org.medishop.pages;

import java.time.Duration;

import org.medishop.commons.Commons;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MedishopLogin extends Commons {

	public MedishopLogin(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css ="input#email_id")
	private WebElement email_address;
	@FindBy(css = "input#password_id")
	private WebElement password;
	@FindBy(css = "input#remember_me_checkbox")
	private WebElement remember_me;
	@FindBy(css = "button#forgot_password_button")
	private WebElement forgot_password;
	@FindBy(css = "button#signin_button")
	private WebElement signIn_button;
	@FindBy(css = "button#fill_demo_button")
	private WebElement fill_the_form_for_me;
	@FindBy(xpath = "//a[text()='Register your clinic']")
	private WebElement register_your_clinic;
	@FindBy(xpath = "//a[text()='Browse the catalogue as a guest']")
	private WebElement browse_the_catalogue_as_a_guest;
	@FindBy(css = "input#reset_email_input")
	private WebElement account_email;
	@FindBy(xpath = "//button[text()='Cancel']")
	private WebElement cancel;
	@FindBy(xpath = "//button[text()='Send reset link']")
	private WebElement send_reset_link;
	@FindBy(css = "button[class='icon-btn']")
	private WebElement closeBtn;
	
	public void fillTheForm() {
		fill_the_form_for_me.click();
		LOGGER.warn("Fill the form for me Activated!");
		remember_me.click();
		LOGGER.warn("Remember me Activated!");
		signIn_button.click();
		LOGGER.warn("Sign In Button Activated");
		LOGGER.warn("Logged In  Successfully");
	}
	public void perform_Login(String email,String passcode) {
		email_address.sendKeys(email);
		password.sendKeys(passcode);
		remember_me.click();
		signIn_button.click();
		LOGGER.warn("Logged In  Successfully");
	}
	public void forgot_password(String emailId) {
		forgot_password.click();
		account_email.sendKeys(emailId);
		send_reset_link.click();
		
	}
	
	
	
}
