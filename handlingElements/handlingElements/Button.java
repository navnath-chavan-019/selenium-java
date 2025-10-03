package handlingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Button {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize(); //This method is used to maximize the window of browser.
		d.get("https://www.facebook.com/"); //This method is used to open new web page in current window.
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@name='login']")).click();
		//click() method can be used on any button it does't need any type of special criteria.
		Thread.sleep(4000);
	  //d.findElement(By.xpath("//button[@name='login']")).submit();
	  //submit() can be only used when given element is in a form or within a form only. 
		d.close();
	}

}
