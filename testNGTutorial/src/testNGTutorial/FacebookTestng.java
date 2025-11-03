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

public class FacebookTestng {
	WebDriver driver;
	@Parameters({"bName"})
	@BeforeClass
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
		driver.get("https://www.facebook.com/");
	}
	@Test(priority=2)
	public void currentURL()
	{
		System.out.println(driver.getCurrentUrl());
	}
	@Test(priority=1,invocationCount=5)
	public void title()
	{
		System.out.println(driver.getTitle());
	}
	@Test(priority=-1,description="login Module")
	public void verifyLogin()
	{
		WebElement emailText = driver.findElement(By.id("email"));
		emailText.sendKeys("Developer@gmail.com");
		WebElement passText = driver.findElement(By.name("pass"));
		passText.sendKeys("Pass234");

	}
	@Test(priority=0)
	public void allURL()
	{
		List<WebElement> aTag = driver.findElements(By.tagName("a"));
        System.out.println("Number of atags in FB: "+aTag.size());	
        for (WebElement aa:aTag)
        {
        	System.out.println(aa.getAttribute("href"));
        	System.out.println(aa.getText());
        	
        }
	}
	@Parameters({"fn","ln"})
	@Test(priority =3,alwaysRun=true)
	public void createNewAccount(String fname,String lname)
	{
		WebElement createNewButton = driver.findElement(By.linkText("Create new account"));
		createNewButton.click();
		WebElement firstname = driver.findElement(By.name("firstname"));
		firstname.sendKeys(fname);
		WebElement lastname = driver.findElement(By.name("lastname"));
		lastname.sendKeys(lname);

		WebElement dayMenu = driver.findElement(By.cssSelector("select#day"));
	    Select daysSelect = new Select(dayMenu);
	    daysSelect.selectByIndex(3);
	    List<WebElement> dayOptions = daysSelect.getOptions();
	    for (WebElement aa:dayOptions)
	    {
	    	System.out.println(aa.getText());
	    }
	    System.out.println("============Month================");
	    WebElement monthMenu = driver.findElement(By.cssSelector("select#month"));
	    Select monthSelect = new Select(monthMenu);
	    monthSelect.selectByValue("2");
	    List<WebElement> monthOptions = monthSelect.getOptions();
	    for(WebElement aa:monthOptions)
	    {
	    	System.out.println(aa.getText());
	    }
	    WebElement yearMenu = driver.findElement(By.cssSelector("select#year"));
	    Select yearSelect = new Select(yearMenu);
	    yearSelect.selectByVisibleText("1999");
	    List<WebElement> yearOptions = yearSelect.getOptions();
	    for(WebElement aa:yearOptions)
	    {
	    	System.out.println(aa.getText());
	    }
	    
		WebElement malebutton = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[4]/span/span[2]/label/input"));
		boolean selected = malebutton.isSelected();
		System.out.println(selected);
		if(selected!=true)
		{
			malebutton.click();
		}
		WebElement mobileNum = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[6]/div/div/input"));
		mobileNum.sendKeys("1234567890");
		WebElement newPassword = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[8]/div/div/input"));
		newPassword.sendKeys("35487478@er");
	}
	@AfterClass
	public void close()
	{
		driver.quit();
	}
		
	


	
		
	


}
