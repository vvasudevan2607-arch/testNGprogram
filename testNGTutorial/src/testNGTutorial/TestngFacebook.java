package testNGTutorial;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestngFacebook {
	
	WebDriver driver;
	@BeforeClass()
	public void launch()
	{
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");
	}
	@Test()
	public void currentUrl()
	{
		System.out.println(driver.getCurrentUrl());
	}
	@Test()
	public void title()
	{
		System.out.println(driver.getTitle());
	}
	@Test()
	public void verifyLogin()
	{
		WebElement emailText = driver.findElement(By.id("email"));
		emailText.sendKeys("Developer@gmail.com");
		WebElement passText = driver.findElement(By.name("pass"));
		passText.sendKeys("Pass234");

	}
	
	@Test()
	public void allUrls()
	{
		List<WebElement> aTag = driver.findElements(By.tagName("a"));
        System.out.println("Number of atags in FB: "+aTag.size());	
        for (WebElement aa:aTag)
        {
        	System.out.println(aa.getAttribute("href"));
        	System.out.println(aa.getText());
        	
        }
        
        
	}
	@AfterClass
	public void close()
	{
		driver.quit();
	}
	
	
}

	



	


