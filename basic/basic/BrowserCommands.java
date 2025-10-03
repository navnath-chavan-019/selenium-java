package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCommands {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/"); //get method is used to launch URL.
		Thread.sleep(2000); //Thread.sleep is used to adding wait in program.
		d.findElement(By.xpath("//input[@name='email']")).sendKeys("navnath_chavan"); //This method is used to enter value in text field.
		Thread.sleep(2000);
		System.out.println(d.findElement(By.xpath("//input[@name='email']")).getAttribute("value"));
		//getAttribute method is used to print inserted value by sendKeys method in console with the help of syso.
		d.findElement(By.xpath("//input[@name='email']")).clear();
		Thread.sleep(3000);
		System.out.println(d.getTitle()); //get title will print web applications title in console using syso syntax.
		System.out.println(d.getCurrentUrl()); //getCurrentUrL will print web url in console using syso syntax.
	 // d.quit(); //will close all tabs in particular browser.
		d.close(); //will close current tab only instead of whole browsers tabs.

	}

}
