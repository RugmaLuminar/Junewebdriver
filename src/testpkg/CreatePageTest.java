package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.CreatePage;

public class CreatePageTest extends Baseclass{
	
	
	@Test
	public void Cptest()
	{
		
		c.createpgclik();
		String actualtitle=c.titleVerification();
		Assert.assertEquals(actualtitle, "Facebook");
	}
	
	@Test
	public void signUpclick()
	{
		c.signUpClick();
	}
	
	@Test
	public void contentVerificationtest()
	{
		String source=c.contentVerification();
		Assert.assertTrue(source.contains("Create a Page"));
	}
	
	@Test
	public void linkCountTest()
	{
		int count=c.linkCount();
		Assert.assertTrue(count==20);
	}
	

}
