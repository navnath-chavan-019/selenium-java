package testngHandlingKeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class PressAndReleaseKey {
	
	@Test
	public void mouseHover() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\drivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://www.google.com/");
		Thread.sleep(2000);
		
		Actions a= new Actions(d);
		//a.moveToElement(d.findElement(By.xpath("//a[text()='Gmail']"))).click().build().perform();
		//this will open gmail in same tab
		
		a.moveToElement(d.findElement(By.xpath("//a[text()='Gmail']"))).keyDown(Keys.CONTROL).click().build().perform();
		//due to keyDown(Keys.CONTROL) this will open gmail in new tab.
		//keyDown(Keys.---) is used to press the key
		//keyUp(Keys.---) is used to release pressed key
		
		//a.moveToElement(d.findElement(By.xpath("//a[text()='Gmail']"))).keyDown(Keys.CONTROL).keyUp(Keys.CONTROL).click().build().perform();
		//in this we used keyDown and keyUp before click so here gmail will open in same tab.
	}	

}
