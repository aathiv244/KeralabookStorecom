package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategorieSelection {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//*[@id=\"navbarCollapse\"]/ul[1]/li[2]/a")
    WebElement categories;

    @FindBy(xpath = "//*[@id=\"navbarCollapse\"]/ul[1]/li[2]/ul/li/div/div/ul/li[3]/a")
    WebElement selectCategory;
    //Click Athmakatha 

    // Book image XPath (absolute) 
    By bookImageXPath = By.xpath("/html/body/div[2]/div/div[3]/div/div/div[2]/div/div[4]/div/div[1]/a/img");
    //Click Cover Image of Book "Chirikku pinnil" by Innocent

    public CategorieSelection(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // Click Categories and choose one
    public void clickCategoryAndSelect() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(categories)).click();
        Thread.sleep(5000);  // wait before next click
        wait.until(ExpectedConditions.elementToBeClickable(selectCategory)).click();
        Thread.sleep(5000);  // wait  before next click

    }

    //  Scroll to the book image and click it
    public void scrollToAndClickBookImage() 
    {
        // Wait until image is present
        WebElement bookImage = wait.until(ExpectedConditions.presenceOfElementLocated(bookImageXPath));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", bookImage);

        // Wait until it is visible and clickable
        
        wait.until(ExpectedConditions.visibilityOf(bookImage));
        wait.until(ExpectedConditions.elementToBeClickable(bookImage));

        // Try clicking normally
        try {
            bookImage.click();
            Thread.sleep(5000); // pause after clicking image

        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bookImage);
        }
    }
}

