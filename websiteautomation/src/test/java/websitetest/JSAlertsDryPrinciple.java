package websitetest;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JSAlertsDryPrinciple extends Base {

	@Test
	public void testWait() {
		
		
		WebElement jsAlertEle = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click for JS Alert']")));
		jsAlertEle.click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		WebElement resultEle = driver.findElement(By.xpath("//p[@id='result']"));
		String msg = resultEle.getText();
		Assert.assertEquals(msg, "You successfully clicked an alert");
		

	}

	@Test

	public void ClickJsConfirmTest() {

	
		WebElement jsAlertEle = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click for JS Confirm']")));
		jsAlertEle.click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.dismiss();
		WebElement resultEle = driver.findElement(By.xpath("//p[@id='result']"));
		String msg = resultEle.getText();
		// Assert.assertEquals(msg, "You clicked: Cancel");
		Assert.assertTrue(msg.equals("You clicked: Cancel"));

	}

	@Test
	public void clickJsPromptTest() {
	
		WebElement jsAlertEle = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click for JS Prompt']")));
		jsAlertEle.click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys("Pavani");
		alert.accept();
		WebElement resultEle = driver.findElement(By.xpath("//p[@id='result']"));
		String msg = resultEle.getText();
		// Assert.assertEquals(msg,"You clicked: Cancel");
		Assert.assertTrue(msg.equals("You entered: Pavani"));
		
	}

}
