package xpathFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains {

		public static void main(String[] args) throws InterruptedException {
			//System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
			WebDriver d=new ChromeDriver();
			d.manage().window().maximize();
			d.get("https://www.facebook.com");
			Thread.sleep(2000);
			d.findElement(By.xpath("//input[contains(@id,'ai')]")).sendKeys("cnavnath@gmail.com");
			Thread.sleep(2000);
			d.close();
			
	}

}
/* same as starts with just instead of starts with we need to use contains, in this method we don't need to give full value of attributes
   instead of we just need to give some value but proper sequence is must be there */
