package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver c=new ChromeDriver();
		c.manage().window().maximize();
		c.get("https://www.facebook.com");
		c.findElement(By.className("inputtext _55r1 _6luy")).sendKeys("Navnath_Chavan");
		c.findElement(By.className("inputtext _55r1 _6luy _9npi")).sendKeys("123123123");
		c.close();
	}

}
