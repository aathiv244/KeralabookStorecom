package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCart {
	 WebDriver driver;
	    WebDriverWait wait;
	    Actions actions;

	    @FindBy(xpath = "//*[@id='productDetailsForm']/div/div[2]/div[1]/div[1]/div/div[3]/div/div/button[1]")
	    WebElement addToCartButton;

	    @FindBy(xpath = "//*[@id='cartTopTotalItems2']")
	    WebElement checkoutButton;

	    @FindBy(xpath = "//*[@id='cartList']/table/tfoot/tr[2]/td[1]/a")
	    WebElement viewCartButton;

	    public AddToCart(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        this.actions = new Actions(driver);
	        PageFactory.initElements(driver, this);
	    }
	    public void scrollSlightly() {
	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,250)"); // scroll down 250 px
	    }

	    public void clickAddToCart() {
	        scrollSlightly();
	        WebElement addCart = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
	        addCart.click();
	        System.out.println("Clicked Add to Cart");
	    }

	    public void clickCheckout() {
	        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
	        System.out.println("Clicked Checkout icon");
	    }

	    public void clickViewCart() {
	        try {
	            wait.until(ExpectedConditions.visibilityOf(viewCartButton));
	            wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();
	            System.out.println("Clicked View Cart");
	        } catch (Exception e) {
	            System.out.println("View Cart normal click failed. Trying JavaScript click");
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartButton);
	        }
	    }

	    public boolean isCartPageLoaded() {
	        return driver.getCurrentUrl().contains("cart");
	    }
	}
