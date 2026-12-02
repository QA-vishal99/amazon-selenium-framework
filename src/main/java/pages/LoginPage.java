package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	private By emailInput = By.xpath("//input[@id='ap_email_login']");
	private By continueBtn = By.xpath("//input[@class='a-button-input']");
	private By passwordInput = By.xpath("//input[@type='password']");
	private By submitBtn = By.xpath("//input[@id='signInSubmit']");

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public void login(String email, String password) {
		type(emailInput, email);
		click(continueBtn);
		type(passwordInput, password);
		click(submitBtn);
	}

}
