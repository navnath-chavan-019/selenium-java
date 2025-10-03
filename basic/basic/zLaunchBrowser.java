package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class zLaunchBrowser {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions cop=new ChromeOptions();
		cop.setBinary("D:/WebDriver/chrome-for-testing/chrome.exe");
		WebDriver d=new ChromeDriver(cop);
		
		d.manage().window().maximize();
		Thread.sleep(2000);
		d.get("https://www.google.com/");
		Thread.sleep(2000);
		
		
		d.findElement(By.name("q"));
		d.findElement(By.name("q")).sendKeys("Java");
		d.findElement(By.name("q")).getDomAttribute("value");
		
		System.out.println(d.findElement(By.name("q")).isDisplayed());
		d.quit();
	}

}
