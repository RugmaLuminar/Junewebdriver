package testngpkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Chromenotification {
	String baseurl="https://www.clubmahindra.com/";
	ChromeDriver driver;
	 @BeforeTest
	 public void setup()
	 {
		 ChromeOptions options = new ChromeOptions();
		 options.addArguments("--disable-notifications");
		 driver=new ChromeDriver(options);
		 driver.get(baseurl);
		 driver.manage().window().maximize();
	 }
	 @Test
	 public void test()
	 {
		 driver.get(baseurl);
		 
	 }

}
