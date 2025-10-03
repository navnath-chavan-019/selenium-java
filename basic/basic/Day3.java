package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.opencart.com/");
		Thread.sleep(2000);
		d.findElement(By.linkText("Login")).click();
		Thread.sleep(2000);
		d.findElement(By.id("input-email")).sendKeys("cnavnath1997@gmail.com");
		Thread.sleep(2000);
		d.findElement(By.id("input-password")).sendKeys("123123123");
		Thread.sleep(2000);
		d.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		d.close();

	}

}
