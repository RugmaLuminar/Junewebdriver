package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

	public static void main(String[] args) {
	
		//Chromedriver
		//Firefox
		//edgedriver
		
		ChromeDriver driver=new ChromeDriver(); //to open chrome browser
		driver.get("https://www.google.com");
		String actualtitle=driver.getTitle();
		String exptitle="google";
		if(actualtitle.equalsIgnoreCase(exptitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
		
		
		

	}

}
