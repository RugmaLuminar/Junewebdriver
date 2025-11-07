package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	ChromeDriver driver;
	
	@Before
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
//	@Test
//	public void titleVerification()
//	{
//		String actualtitle=driver.getTitle();
//		String exp="Facebook";
//		if(actualtitle.equals(exp))
//		{
//			System.out.println("pass");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
//	}
	
	@Test
	public void login()
	{
		driver.findElement(By.name("email")).sendKeys("abac@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("abc123");
		driver.findElement(By.name("login")).click();	
	}
	
	
	@After
	public void tearDown()
	{
		//driver.quit();
	}
	
	
	

}
