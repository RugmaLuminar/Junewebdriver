package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionpgm {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com");
	}
	
	@Test      
	public void test()
	{
		String actualtitle=driver.getTitle();
		String exp="Ebay";
		Assert.assertEquals(actualtitle, exp,"title verification failed");
		
	}
	@Test
	public void logo()
	{
		boolean log=driver.findElement(By.xpath("//*[@id=\"gh\"]/section/div/a")).isDisplayed();
		Assert.assertTrue(log);
	}
	

}
