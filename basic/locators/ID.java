package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver a=new ChromeDriver();
		a.manage().window().maximize();
		a.get("https://www.facebook.com");
		Thread.sleep(2000);
		a.findElement(By.id("email")).sendKeys("nav9ch@gmail.com");
		Thread.sleep(2000);
		a.findElement(By.id("pass")).sendKeys("123123123");
		Thread.sleep(2000);
		a.close();

	}

}
