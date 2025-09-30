package testpkg;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.KeralaBookLogin;
import utilspkg.ExcelUtils;

public class LoginTest extends BaseClass {
		    KeralaBookLogin loginpage;

		    @BeforeMethod
		    public void beforeMethod() {
		    	loginpage = new KeralaBookLogin(driver);
		    }

		    @Test
		    public void verifyLoginWithValidCredentials() {
		        String excelPath = "C:\\Users\\HP\\Desktop\\Book11.xlsx";
		        String sheetName = "Sheet1";
		        int rowCount = ExcelUtils.getRowCount(excelPath, sheetName);

		        boolean anyLoginSuccessful = false;

		        for (int i = 1; i <= rowCount; i++) {
		            String email = ExcelUtils.getCellValue(excelPath, sheetName, i, 0);
		            String password = ExcelUtils.getCellValue(excelPath, sheetName, i, 1);

		            System.out.println("Trying login with: " + email + " / " + password);

		            obj.AcctCreation(); // Open login form
		            obj.EnterBox(email, password);
		            obj.LoginClick();

		            if (obj.isLoginSuccessful()) {
		                System.out.println("Login successful for: " + email);
		                anyLoginSuccessful = true;
		                break;

		                // Do NOT logout, stay logged in as this user
		                
		                // Do NOT break, continue trying next users (if you want)
		                // or break here if you want to stop at first success
		                
		            } else {
		                System.out.println("Login failed for: " + email);

		                // Navigate back to homepage or login page for next attempt
		                
		                driver.get("https://keralabookstore.com/");
		                loginpage = new KeralaBookLogin(driver);
		            }
		        }
		    }
		}

