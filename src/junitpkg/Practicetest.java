package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicetest {
	ChromeDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test
	public void titleVerification()
	{
		String actualTitle=driver.getTitle();
		String expTitle="Test Login";
		if(actualTitle.equals(expTitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	
	@Test
	public void logintest() throws Exception
	{
		Thread.sleep(3000);
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@class='btn']")).click();
		
		
		
	}
	
	
	
	

}
