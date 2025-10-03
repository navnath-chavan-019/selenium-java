package testngHandlingKeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingAutoSuggestion {
	
	@Test
	public void mouseHover() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\drivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://jqueryui.com/autocomplete/");
		Thread.sleep(2000);
		
		d.switchTo().frame(0);
		d.findElement(By.xpath("//input[@id='tags']")).sendKeys("a");
		Thread.sleep(2000);
		
		/*d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);*/
		
		for(int a=1; a<=8; a++) {
			d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(2000);
		}
		
		
		d.findElement(By.xpath("//input[@id='tags']")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
		d.close();
		
	}
}
