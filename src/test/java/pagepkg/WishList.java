package pagepkg;

import java.time.Duration;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WishList {
	 WebDriver driver;
	    WebDriverWait wait;
	    JavascriptExecutor js;
	    Actions actions;

	    @FindBy(xpath = "//*[@id='navbarCollapse']/ul[1]/li[5]/a")
	    WebElement newBooksButton;

	    @FindBy(xpath = "/html/body/div[2]/div/div[2]/div[3]/div/nav/ul/li[2]/a")
	    WebElement nextButton;

	    @FindBy(xpath = "/html/body/div[2]/div/div[2]/div[2]/div[6]/div/div[3]/div[1]/button[2]/span")
	    WebElement wishlistIcon;

	    @FindBy(xpath = "/html/body/header/div[2]/div/div/div/span[4]/a")
	    WebElement wishlistHeader;

	    public WishList(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        js = (JavascriptExecutor) driver;
	        actions = new Actions(driver);
	        PageFactory.initElements(driver, this);
	    }

	    // Highlight element with red border 
	    private void highlightElement(WebElement element) {
	        js.executeScript("arguments[0].style.border='3px solid red'", element);
	    }

	    // Scroll to element and center in view
	    private void scrollIntoViewCenter(WebElement element) {
	        js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", element);
	    }

	    // Safe click with hover, highlight, wait
	    private void safeClick(WebElement element, String name) throws InterruptedException {
	        wait.until(ExpectedConditions.visibilityOf(element));
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	        scrollIntoViewCenter(element);
	        highlightElement(element);
	        actions.moveToElement(element).perform();
	        Thread.sleep(2000); // Show hover & border

	        try {
	            element.click();
	            System.out.println("Clicked: " + name);
	        } catch (ElementClickInterceptedException e) {
	            System.out.println("Click intercepted on " + name + ". Using JS click");
	            js.executeScript("arguments[0].click();", element);
	        }
	        Thread.sleep(1500);
	    }

	    // Main flow method
	    public void completeWishlistFlow() throws InterruptedException {
	        System.out.println("Starting wishlist flow");

	        //  Click "New Books"
	        safeClick(newBooksButton, "New Books");

	        //  Scroll to and click "Next" button
	        wait.until(ExpectedConditions.visibilityOf(nextButton));
	        wait.until(ExpectedConditions.elementToBeClickable(nextButton));

	        scrollIntoViewCenter(nextButton);
	        highlightElement(nextButton);
	        actions.moveToElement(nextButton).perform();
	        Thread.sleep(2000); 
	        // Delay for visibility

	        try {
	            nextButton.click();
	            System.out.println("Visibly clicked Next button");
	        } catch (ElementClickInterceptedException e) {
	            System.out.println("Next click intercepted. Using JS fallback.");
	            js.executeScript("arguments[0].click();", nextButton);
	            Thread.sleep(1000);
	        }

	        Thread.sleep(3000); // Wait for next page to load fully

	        //  Click the Wishlist icon under the book want to add to our wishlist
	        safeClick(wishlistIcon, "Wishlist (Heart) Icon");

	        //  Scroll to top
	        js.executeScript("window.scrollTo({ top: 0, behavior: 'smooth' });");
	        Thread.sleep(1500);

	        //  Click Wishlist icon at top
	        safeClick(wishlistHeader, "Top Wishlist Header Icon");

	        System.out.println("Wishlist flow completed");
	    }
	}