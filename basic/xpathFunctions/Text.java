package xpathFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Text {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com");
		Thread.sleep(2000);
		d.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
	 /* d.findElement(By.xpath("//a[starts-with(text(),'Forgotten ')]")).click();
		d.findElement(By.xpath("//a[contains(text(),'password?')]")).click(); */
		Thread.sleep(2000);
		d.close();
		

	}

}
       // text() method can used for links or buttons only.
	   // even starts-with and contain method can be used along with text method.