package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class IfStatementTest {
	
	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "jdj");)
		WebDriver d=new FirefoxDriver();
		d.manage().window().maximize();
		d.get("https://www.google.com");
		Thread.sleep(2000);
		d.findElement(By.name("q")).sendKeys("gotchya...");
		d.findElement(By.name("q")).sendKeys(Keys.ENTER);
		System.out.println(d.getCurrentUrl());
		Thread.sleep(2000);
		d.quit();
	}

}
