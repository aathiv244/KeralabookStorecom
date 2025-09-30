package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.AddToCart;
import pagepkg.CategorieSelection;
import pagepkg.KeralaBookLogin;
import pagepkg.Logout;
import pagepkg.WishList;

public class BaseClass {
	public static WebDriver driver;
	public static KeralaBookLogin obj;
	public static CategorieSelection obb;
    public static AddToCart ob;
    public static WishList obt;
    public static Logout obc;
	@BeforeTest
	public void setUP()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://keralabookstore.com/");
	}
	@BeforeMethod()
	public void method()
	   {
		obj=new KeralaBookLogin(driver);
		obb=new CategorieSelection(driver);
	    ob = new AddToCart(driver);
	    obt=new WishList(driver);
	    obc=new Logout(driver);
	   }
	}


