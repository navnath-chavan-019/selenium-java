package xpathFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class StartsWith {

		public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com");
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[starts-with(@id,'em')]")).sendKeys("cnavnath@gmail.com");
		Thread.sleep(2000);
		d.close();
		
	}

}

  /* while using starts-with method we will need to use , instead of = sign
     And also in starts-with method we don't need to give full attribute value
     like value of [@id='email'] instead we'll give (@id,'e') */