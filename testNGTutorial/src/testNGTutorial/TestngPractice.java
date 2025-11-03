package testNGTutorial;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestngPractice {
	WebDriver driver;
	@BeforeClass(alwaysRun=true)
	public void launch()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.rediff.com/");
	}
	@Test(priority=-1)
	public void currentUrl()
	{
		System.out.println(driver.getCurrentUrl());
	}
	
	@Test(priority=1)
	public void title()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test(priority=-2)
	public void createButton()
	{
		WebElement createNew = driver.findElement(By.xpath("//a[text()='Create Account']"));
		createNew.click();
	}
	@Test(priority=2)
	public void rediffMail()
	{
		WebElement name = driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
		name.sendKeys("tester");
		WebElement id = driver.findElement(By.xpath("//input[@placeholder='Enter Rediffmail ID']"));
		id.sendKeys("ms.reg123");
		WebElement checkId = driver.findElement(By.xpath("//input[@value='Check availability']"));
		checkId.click();
		WebElement passWord = driver.findElement(By.id("newpasswd"));
		passWord.sendKeys("tester123");
		WebElement reTypePass = driver.findElement(By.cssSelector("input[placeholder='Retype password']"));
		reTypePass.sendKeys("tester123");
	}
		
	@Test(priority=3)	
	public void dropDown() {
		WebElement days = driver.findElement(By.cssSelector("select.day"));
		Select daysMenu = new Select(days);
		daysMenu.selectByIndex(26);
		WebElement month = driver.findElement(By.cssSelector("select.month"));
		Select monthMenu = new Select(month);
		monthMenu.selectByValue("06");
		WebElement years = driver.findElement(By.cssSelector("select.year"));
		Select yearsMenu = new Select(years);
		yearsMenu.selectByValue("1999");
		WebElement radioButton = driver.findElement(By.xpath("//input[@value='f']"));
		radioButton.click();
		WebElement country = driver.findElement(By.cssSelector("select#country"));
		Select countryMenu = new Select(country);
		countryMenu.selectByVisibleText("Maldives");
		WebElement recoveryEmail = driver.findElement(By.xpath("//input[@placeholder='Enter recovery email']"));
		recoveryEmail.sendKeys("ms.reg123");
		//WebElement clickButton = driver.findElement(By.cssSelector("input.nomargin"));
		//clickButton.click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement register = driver.findElement(By.cssSelector("input#Register"));
		js.executeScript("arguments[0].scrollIntoView();", register);
		WebElement listClick= driver.findElement(By.cssSelector("div.countryCodeText"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(listClick)).click();
	    List<WebElement> listMenu = driver.findElements(By.cssSelector("div#country_id>ul>li:nth-of-type(116)"));
		for( WebElement aa:listMenu)
		{
			if(aa.getText().startsWith("Maldives"))
			{
				aa.click();
			}
		}
	}
	    @AfterClass
		public void close()
		{
			driver.quit();
		}
	
	}

	
		
			
				
	


