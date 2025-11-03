package testNGTutorial;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TaskTestNg {
	WebDriver driver;
	@Parameters({"bname"})
	@BeforeClass(alwaysRun=true)
	public void launch(String browserName)
	{
		if(browserName.equalsIgnoreCase("Chrome"));
		{
		driver = new ChromeDriver();
		}
		if(browserName.equalsIgnoreCase("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		else
		{
			System.out.println("please enter chrome or firefox");
		}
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
	public void allURL()
	{
		List<WebElement> divTag = driver.findElements(By.tagName("div"));
        System.out.println("Number of divtags in FB: "+divTag.size());
        List<WebElement> buttonTag = driver.findElements(By.tagName("button"));
	    System.out.println("Number of buttontags in FB: "+buttonTag.size());
	    List<WebElement> scriptTag = driver.findElements(By.tagName("script"));
	    System.out.println("Number of scripttags in FB: "+scriptTag.size());
		List<WebElement> aTag = driver.findElements(By.tagName("a"));
        System.out.println("Number of atags in FB: "+aTag.size());	
        for (WebElement aa:aTag)
        {
        	System.out.println(aa.getAttribute("href"));
        	System.out.println(aa.getText());
        }
	}
	@Parameters({"ml","ps"})
	@Test(priority =-1)
	public void verifyLogin(String mail,String pass)
	{
		WebElement eMail = driver.findElement(By.xpath("//input[@id='email']"));
		eMail.sendKeys(mail);
		WebElement passWord = driver.findElement(By.xpath("//input[@type='password']"));
		passWord.sendKeys(pass);
//    WebElement loginButton = driver.findElement(By.xpath("//button[@name='login']"));
//		loginButton.click();
	}
	@Parameters({"fn","ln","mn","np"})
	@Test(priority=1)
	public void createNewAccount(String fname,String lname,String mnumber,String npass)
	{
		WebElement createNew = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[5]/a"));
		createNew.click();
		WebElement firstName = driver.findElement(By.xpath("//input[@name='firstname']"));
		firstName.sendKeys(fname);
		WebElement lastName = driver.findElement(By.xpath("//input[@name='lastname']"));
		lastName.sendKeys(lname);
		WebElement days = driver.findElement(By.xpath("//select[@id='day']"));
		Select daysMenu = new Select(days);
		daysMenu.selectByIndex(26);
		WebElement month = driver.findElement(By.xpath("//select[@id='month']"));
		Select monthMenu = new Select(month);
		monthMenu.selectByIndex(06);
		WebElement year = driver.findElement(By.xpath("//select[@id='year']"));
		Select yearMenu = new Select(year);
		yearMenu.selectByVisibleText("1999");
		WebElement malebutton = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[4]/span/span[2]/label/input"));
		boolean selected = malebutton.isSelected();
		System.out.println(selected);
		if(selected!=true)
		{
			malebutton.click();
		}
		WebElement mobileNumber = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[2]/div/div[2]/div/div/div[1]/form/div[1]/div[6]/div/div[1]/input"));
        mobileNumber.sendKeys(mnumber);
        WebElement newPass = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[2]/div/div[2]/div/div/div[1]/form/div[1]/div[8]/div/div[1]/input"));
		newPass.sendKeys(npass);
		
	}
	@AfterClass
	public void close()
	{
		driver.quit();
	}
	
	
		
		
	

}
