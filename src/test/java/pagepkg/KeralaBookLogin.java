package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KeralaBookLogin {
	WebDriver driver;
    WebDriverWait wait;

	@FindBy(xpath="//a[contains(text(),'My Account')]")
	WebElement Myaccount;

	@FindBy(xpath="//*[@id=\"user\"]")
	WebElement Emaill;

	@FindBy(xpath="//input[@id=\"password\"]")
	WebElement Passd;
	
	@FindBy(xpath="//input[@value=\"Login with Email and Password\"]")
	WebElement Login;
	
	public KeralaBookLogin(WebDriver driver) 
	{
	    this.driver=driver;
	    PageFactory.initElements(driver,this);
	}                                                                       
	public void AcctCreation()
	{
	    Myaccount.click();
	}
	public void EnterBox(String email, String passward)
	{
	Emaill.clear();
    Emaill.sendKeys(email);
    Passd.clear();
    Passd.sendKeys(passward);
	}
	public void LoginClick()
	{
		Login.click();
		
	}
	 public boolean isLoginSuccessful() {
	        try {
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logout')]")));
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	}
 
