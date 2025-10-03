package handlingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextField {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize(); //This method is used to maximize the window of browser.
		d.get("https://www.facebook.com/"); //This method is used to open new web page in current window.
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@name='email']")).sendKeys("c.navnath1997@gmail.com");
		//sendKeys() method is used to give some input in text field or input box.
		Thread.sleep(2000);
		//System.out.println(d.findElement(By.xpath("//input[@name='email']")).getAttribute("value"));
		//getAttribute method is used to get text from text field or input box.
		Thread.sleep(2000);
		d.findElement(By.xpath("//input[@name='email']")).clear();
		//clear() method is used to clear input given in text field or input box.
		Thread.sleep(2000);
		d.close();
	}

}
