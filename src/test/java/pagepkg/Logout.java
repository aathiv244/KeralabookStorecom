package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Logout {
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="/html/body/header/div[2]/div/div/div/span[6]/a[2]")
	WebElement Logout;
	
	public  Logout(WebDriver driver) 
	{
	    this.driver=driver;
	    PageFactory.initElements(driver,this);
	    wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	public void Logoutclick() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(Logout));
	    wait.until(ExpectedConditions.elementToBeClickable(Logout));
	    Logout.click();
	}
}
