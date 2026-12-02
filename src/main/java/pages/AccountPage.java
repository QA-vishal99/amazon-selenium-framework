package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
	
	private By primeBtn = By.xpath("//div[@data-card-identifier='Prime']");
	private By primeBtn1 = By.xpath("//th[contains(., '1,499')]");
	private By primeBtn2 = By.xpath("//span[@id='a-autoid-2']");
	private By priceText = By.xpath("(//span[@id='prime_bold'])[2]");
	

	public AccountPage(WebDriver driver) {
		super(driver);
	}
	
	public void primeBtn() {
		click(primeBtn);
		click(primeBtn1);
		click(primeBtn2);
	}
	
	public String actualText() {
		waitForVisibility(priceText);
		String text = waitForClickable(priceText).getText();
		return text;
	}
	
	
	
	

}
