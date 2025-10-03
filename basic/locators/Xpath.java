package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver f=new ChromeDriver();
		f.manage().window().maximize();
		f.get("https://www.facebook.com");
		Thread.sleep(2000);
		
		System.out.println(f.getCurrentUrl());
		System.out.println(f.getTitle());
		
		f.findElement(By.xpath("//input[@id='email']")).sendKeys("Navnath_Chavan");
		Thread.sleep(2000);
		f.findElement(By.xpath("//input[@id='pass']")).sendKeys("123123123");
		Thread.sleep(5000);
		f.findElement(By.xpath("//div[@class='_9lsb _9ls8']")).click();
		Thread.sleep(5000);
		f.findElement(By.xpath("//div[@class='_6ltg']")).click();
		Thread.sleep(9000);
		f.close();
	}

}
