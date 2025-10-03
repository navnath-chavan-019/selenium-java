package handlingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

		public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
			WebDriver d=new ChromeDriver();
			d.manage().window().maximize();
			d.get("https://www.facebook.com/");
			Thread.sleep(2000);
			d.findElement(By.xpath("//a[text()='Create New Account']")).click();
			Thread.sleep(2000);
			d.findElement(By.xpath("//input[@value='2']")).click();
			Thread.sleep(2000);
			System.out.println(d.findElement(By.xpath("//input[@value='2']")).isSelected());
			d.close();

	}

}
