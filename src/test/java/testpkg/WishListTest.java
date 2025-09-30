package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class WishListTest extends BaseClass {

	    @Test
	    public void WishlistFlow() {
	        System.out.println("Starting testWishlistFlow test");

	        try {
	            // Call full flow from Page class
	            obt.completeWishlistFlow();

	            // Assert current URL contains 'wishlist'
	            
	            String currentUrl = driver.getCurrentUrl();
	            Assert.assertTrue(currentUrl.contains("wishlist"), "User did not reach the Wishlist page");
	            System.out.println("successfully reached the Wishlist page");

	        } catch (Exception e) {
	            e.printStackTrace();
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
	    }
}
