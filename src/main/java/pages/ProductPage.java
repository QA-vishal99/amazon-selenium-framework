package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {
	
	private By productItem = By.xpath("//span[contains(text(), 'Galaxy S26 5G ')]");
	private By cartBtn = By.xpath("//span[@id='nav-cart-count']");
	private By addToCart = By.xpath("(//span[@id='submit.add-to-cart'])[2]");
	
	private By productLink = By.xpath("(//a[contains(@href, 'B0BJ23Y93P')])[6]");
    private By sizeOption = By.xpath("//input[@aria-labelledby='size_name_2-announce']");
    private By colorOption = By.xpath("(//input[@aria-labelledby='color_name_8-announce'])[1]");
    private By colorOption1 = By.xpath("//span[@id='inline-twister-expanded-dimension-text-color_name']");
    private By selectedColorText = By.xpath("//span[@id='inline-twister-expanded-dimension-text-color_name']");
	
    private By filter1 = By.xpath("//div[@class='a-section']/a/i");
    private By filter2 = By.xpath("//li[@id='p_n_g-101015233022111/207199036031']/span");
    private By filter3 = By.xpath("//li[@id='p_country_of_origin-bin/IN']/span");
    private By sugnElements = By.xpath("//div[@data-cy='title-recipe']/a/h2/span");
    
    private By productName5 = By.xpath("//h2[contains(@aria-label, 'WH-CH720N')]//span");
    private By wishListIcon = By.xpath("//input[@id='add-to-wishlist-button-submit']");
    private By apply = By.xpath("//span[@id='huc-view-your-list-button']//a");
    
    private By prdtCartBtn = By.xpath("//input[@name='submit.addToCart']");
    private By prdtCartBtn1 = By.xpath("//input[@name='submit.addToCart']"); //div[@data-csa-c-item-id='B09XS7JWHH']/span//input
    private By cartLogo = By.xpath("//span[@id='nav-cart-count']");
    private By goToCart = By.xpath("//div[@id='ewc-cart-button-loaded-retail']//a[contains(text(),'Go to Cart')]");
    private By prdtCartBtn2 = By.xpath("//h2[contains(@aria-label, 'WH-CH720N')]//span");
    private By deliveryIcon = By.xpath("//div[@id='contextualIngressPtLabel_deliveryShortLine']");
    private By pincodeEnter = By.xpath("//input[@class='GLUX_Full_Width a-declarative']");
    private By applyBtn = By.xpath("(//span[@class='a-button-inner a-declarative'])[3]");
    private By locationText = By.id("glow-ingress-line2");
    
    private By filter4 = By.xpath("//span[contains(text(),'₹30,000 - ₹50,000')]");
    private By filterProduct = By.cssSelector(".a-price-whole");

	public ProductPage(WebDriver driver) {
		super(driver);
	}
	
	
	public void clickOnProduct() {
		click(productItem);
	}
	
	public void prdtCartBtn1() {
		click(prdtCartBtn1);
	}
	
	public void prdtCartBtn2() {
		click(prdtCartBtn2);
	}
	
	public void switchToProductWindow() {
        switchToNewWindow();
    }

    public int getCartCount() {
        String countText = getText(cartBtn);
        return Integer.parseInt(countText.trim());
    }

    public void clickAddToCart() {
        click(addToCart);
    }
    
    public void selectFirstProduct() {
        click(productLink);
    }

    public void selectSize() {
        click(sizeOption);
    }

    public void selectColor() {
        click(colorOption);
    }
    
    public String colorText() {
    	String text = getText(colorOption1);
		return text;
    }

    public String getSelectedColor() {
        return getText(selectedColorText).trim();
    }
    
    public void selectFilter() {
    	   click(filter1);
    	   click(filter2);
    	   click(filter3);
    }
    
    public ArrayList<String> getSearchSuggestionsText() {
    	waitForVisibility(sugnElements);
    List<WebElement> suggestionElements = findElements(sugnElements);
    ArrayList<String> list = new ArrayList<>();
    
    for (WebElement element : suggestionElements) {
        String text = element.getText().trim();
        list.add(text);
    }
    
    return list;
    }
	
    public void productName5() {
    	click(productName5);
    }
    
    public void wishLishtAction() {
    	click(wishListIcon);
    	click(apply);
    }
    
    public void cartBtn() {
    	click(prdtCartBtn);
    	waitForTextToBePresent(cartLogo, "1");
    }
    
    
    public void cartLogo() {
    	waitForClickable(cartLogo).click();
    }
    
    public void goToCart() {
    	waitForClickable(goToCart).click();
    }
    
    
    public void pincodeChange(String pincode) {
    	click(deliveryIcon);
        type(pincodeEnter, pincode);
        click(applyBtn);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locationText, pincode));
    }
    
    public String locationText() {
    	return getText(locationText);
    	
    }
    
    public List<Integer> getProductPrices() {
    	    click(filter4);
        waitForVisibility(filterProduct);
        List<WebElement> priceElements = driver.findElements(filterProduct);
        List<Integer> prices = new ArrayList<>();
        
        for (WebElement elem : priceElements) {
            String cleanText = elem.getText().replaceAll("[^0-9]", "");
            if (!cleanText.isEmpty()) {
                prices.add(Integer.parseInt(cleanText));
            }
        }
        return prices;
    }
    
    
	
	
	

}
