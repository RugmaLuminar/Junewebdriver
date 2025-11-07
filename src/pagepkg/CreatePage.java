package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatePage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"reg_pages_msg\"]/a")
	WebElement CreatePagelink;
	
	@FindBy(xpath="//*[@id=\"blueBarDOMInspector\"]/div/div[2]/div/div/span/a")
	WebElement signupbutton;
	
	@FindBy(tagName = "a")
	List<WebElement> linkslist;
	
	
	
	public CreatePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void createpgclik()
	{
		CreatePagelink.click();
	}
	
	public String titleVerification()
	{
		return driver.getTitle();
	}
	
	public void signUpClick()
	{
		signupbutton.click();
	}
	public String contentVerification()
	{
		return driver.getPageSource();
	}

	public int linkCount()
	{
		return linkslist.size();
	}
	
	
}
