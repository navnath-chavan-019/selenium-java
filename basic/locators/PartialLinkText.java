package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class PartialLinkText {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver e=new ChromeDriver();
		e.manage().window().maximize();
		e.get("https://www.facebook.com");
		e.findElement(By.partialLinkText("Forg")).click();
		Thread.sleep(2000);
		e.close();

	}

}
