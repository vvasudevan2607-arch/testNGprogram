package testNGTutorial;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RahulShettyApplication {
	WebDriver driver;
	@Parameters({"bName"})
	@BeforeClass(alwaysRun = true)
	public void launch(String browserName)
	{
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		if(browserName.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else
		{
			System.out.println("please enter Chrome or firefox");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com");
	}
	
	@Test(priority=-1)
	public void currentURL()
	{
		System.out.println(driver.getCurrentUrl());
	}
	
	@Test(priority=1)
	public void title()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test(priority=2)
	public void radioButton()
	{
		WebElement radioButton = driver.findElement(By.name("radioButton"));
		radioButton.click();
	}
	
	@Test(priority=-2)
	public void dropDown()
	{
		WebElement select = driver.findElement(By.id("dropdown-class-example"));
		Select selectMenu = new Select(select);
		selectMenu.selectByIndex(1);
	}
	
	@Test(priority=3)
	public void checkBox()
	{
		WebElement checkBox = driver.findElement(By.xpath("/html/body/div/div[4]/fieldset/label[2]/input"));
		checkBox.click();
	}
	
	@Test(priority=-4)
	public void alert() throws InterruptedException
	{
		WebElement alertButton = driver.findElement(By.id("alertbtn"));
		alertButton.click();
		Thread.sleep(1000);
		Alert alt = driver.switchTo().alert();
		alt.accept();
	}
	
	@Test(priority=4)
	public void webTable()
	{
		List<WebElement> headingRow = driver.findElements(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr"));
		for(int i=1;i<=headingRow.size();i++)
		{
			List<WebElement> headingColoumn = driver.findElements(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr["+i+"]/th"));
			for(int j=1;j<=headingColoumn.size();j++)
			{
				
				String text = driver.findElement(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr["+i+"]/th["+j+"]")).getText();
				System.out.print(text  +"    ");
			}
			System.out.println();
		}
	         List<WebElement> tbodyRow = driver.findElements(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr"));
	        for(int i=1;i<=tbodyRow.size();i++)
	        {
		    List<WebElement> tbodyColoumn = driver.findElements(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr["+i+"]/td"));
		    for(int j=1;j<=tbodyColoumn.size();j++)
		     {
			String text = driver.findElement(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr["+i+"]/td["+j+"]")).getText();
			System.out.print(text  +"  ");
		    }
		    System.out.println();
	        }
	
	}
	
	@Test(priority=-5)
	public void mouseHover()
	{
		WebElement mouseHover = driver.findElement(By.id("mousehover"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseHover).perform();
		act.contextClick().perform();
	}
	
	@Test(priority=5)
	public void frame()
	{
		WebElement mouseHover =driver.findElement(By.id("mousehover"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseHover).perform();
		WebElement topLink = driver.findElement(By.linkText("Top"));
		topLink.click();
		
	}
	
	@AfterClass
	public void frameHandling()
	{
		driver.quit();
	}
				
	

	
	
	

}
