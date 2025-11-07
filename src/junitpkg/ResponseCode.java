package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode {
	
	String link="https://www.facebook.com";
	
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(link);
		HttpURLConnection con= (HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200)
		{
			System.out.println("succesful"+link);
		}
		
		
		
		
	}
	

}


//float f1=3.4f;
//double d=(double)f;