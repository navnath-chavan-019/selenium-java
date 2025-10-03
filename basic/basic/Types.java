package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Types {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		d.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(2000);
		d.findElement(By.id("identify_email")).sendKeys("nav9ch@gmail.com");
		Thread.sleep(2000);
		d.findElement(By.id("did_submit")).click();
		Thread.sleep(10000);
		d.close();
	}

}
