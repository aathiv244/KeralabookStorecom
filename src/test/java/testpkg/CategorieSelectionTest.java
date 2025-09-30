package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.CategorieSelection;

public class CategorieSelectionTest extends BaseClass {

	    @Test
	    public void clickCategoryAndBookImage() throws InterruptedException {
	        // Initialize page object
	        CategorieSelection obb = new CategorieSelection(driver);

	        // Click the category dropdown and select the category
	         obb.clickCategoryAndSelect();
	         
	         Thread.sleep(2000);

	        // Scroll to the book image and click it
	        obb.scrollToAndClickBookImage();
	    }
}
