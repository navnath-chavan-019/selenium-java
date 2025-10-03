package handlingElements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCommands {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize(); //This method is used to maximize the window of browser.
		d.get("https://www.facebook.com/"); //This method is used to open new web page in current window.
		Thread.sleep(2000);
		System.out.println(d.getTitle()); //This method is used to get Title of current page.
		Thread.sleep(2000);
		System.out.println(d.getCurrentUrl()); //This method is used to get URL of current page.
		Thread.sleep(2000);
	  //d.quit();  //This method is used to close all tabs of opened browser.
		d.close(); //This method is used to close current tab only of currently opened browsers.

	}

}
