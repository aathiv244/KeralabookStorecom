package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class LogoutTest extends BaseClass {
		@Test(priority=5)
		public void test() throws InterruptedException
		
		{
			obc.Logoutclick();
		}
}
