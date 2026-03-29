package websitetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {
	WebDriverWait wait;
	WebDriver driver;
	
	@BeforeMethod
	public void preReq()
	{
		System.out.println("I am in Before Method");
		WebDriver driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
	}
	
@AfterMethod
	public void tearDown()
	{
	System.out.println("I am in After Method");
		driver.quit();
		System.out.println("Brower is Closed");
	}

}
