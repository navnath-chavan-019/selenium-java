package handlingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class CheckBox {

		//this program contains some error with check box click.
		public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@id='checkbox1']"));
		System.out.println(d.findElement(By.xpath("//input[@id='checkbox1']")).isSelected());
		d.findElement(By.xpath("//input[@id='checkbox2']")).click();
		System.out.println(d.findElement(By.xpath("//input[@id='checkbox2']")).isSelected());
		d.close();
		

	}

}
