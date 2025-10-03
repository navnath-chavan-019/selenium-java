package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Name {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver b=new ChromeDriver();
		b.manage().window().maximize();
		b.get("https://www.facebook.com");
		b.findElement(By.name("email")).sendKeys("nav9ch@gmail.com");
		Thread.sleep(2000);
		b.findElement(By.name("pass")).sendKeys("123123123");
		Thread.sleep(2000);
		b.findElement(By.name("login")).click();
		Thread.sleep(5000);
		b.close();
	}

}
