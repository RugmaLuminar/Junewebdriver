package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.FbloginPage;

public class FbloginTest extends Baseclass{
	
	
	
	@Test
	public void logintest()
	{
		FbloginPage loginpage=new FbloginPage(driver);
		loginpage.setValues("abc@gmail.com", "abc123");
		loginpage.loginclick();
		driver.navigate().back();
	}
	
	

}
