package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishListPage extends BasePage {
	
	private By productItem = By.xpath("//a[contains(@id, 'itemName') and contains(text(), 'WH-CH720N')]");
	private By deleteBtn = By.xpath("//input[@name='submit.deleteItem']");
	private By deletedBadge = By.xpath("//li[@data-id='I1WSVUUCFRO6']//i/following-sibling::div");
	
	
	public WishListPage(WebDriver driver) {
		super(driver);
		
	}
	
	// 1. Verify if the product is displayed in the wishlist
    public boolean isProductDisplayed() {
        return waitForVisibility(productItem).isDisplayed();
    }

    // 2. Click the delete button
    public void clickDelete() {
        click(deleteBtn);
    }

    // 3. Verify if the deletion confirmation badge is displayed
    public boolean isDeletedBadgeDisplayed() {
        return waitForVisibility(deletedBadge).isDisplayed();
    }
	
	

}
