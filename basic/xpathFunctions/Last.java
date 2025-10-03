package xpathFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Last {
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com");
		Thread.sleep(2000);
		d.findElement(By.xpath("//div[@class='_6ltg']/a")).click();
		Thread.sleep(5000);
		d.findElement(By.xpath("//span[@class='_5k_3']/span[last()]")).click(); //last() value will be selected from 1/4.
		Thread.sleep(2000);
		d.close();
	}

}
