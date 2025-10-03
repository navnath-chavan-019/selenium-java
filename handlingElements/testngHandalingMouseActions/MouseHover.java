package testngHandalingMouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHover {
	
	@Test
	public void mouseHover() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://www.orangehrm.com/");
		Thread.sleep(2000);
		
		Actions a=new Actions(d);
		a.moveToElement(d.findElement(By.xpath("//a[text()='Platform']"))).perform();
		Thread.sleep(2000);
		a.moveToElement(d.findElement(By.xpath("//li[contains(text,'Culture')]"))).perform();
		Thread.sleep(2000);
		d.findElement(By.linkText("Career Development")).click();
		
		//a.moveToElement(d.findElement(By.linkText("Career Development"))).click().build().perform();
		//when we use 2 methods in single line (ex. a.moveToElement and .click), then we need to use .build().perform()
		
		Thread.sleep(2000);
		
		d.quit();
		
	}

}
