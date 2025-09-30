package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.AddToCart;

public class AddTocartTest extends BaseClass{

	 @Test
	    public void ViewCart() throws InterruptedException {
	        AddToCart ob = new AddToCart(driver);
	
	        ob.clickAddToCart();
	        Thread.sleep(2000); // wait for UI update
	
	        ob.clickCheckout();
	        Thread.sleep(2000); // wait for cart to expand
	
	        ob.clickViewCart();
	        Thread.sleep(2000); // allow navigation
	
	    }

}
