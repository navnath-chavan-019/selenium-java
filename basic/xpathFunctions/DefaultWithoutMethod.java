package xpathFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DefaultWithoutMethod {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--remote-allow-origins=*");
		WebDriver d=new ChromeDriver(copt);
		d.manage().window().maximize();
		
		d.get("https://www.facebook.com");
		Thread.sleep(2000);
		d.findElement(By.xpath("//div[@class='_6ltg']/a")).click();
		Thread.sleep(5000);
		d.findElement(By.xpath("//span[@class='_5k_3']/span")).click(); //If there are many options like one of three (1/3) then without any method it will select first default value.
		Thread.sleep(4000);
		d.close();

	}

}
