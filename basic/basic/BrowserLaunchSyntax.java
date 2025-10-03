package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserLaunchSyntax {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\WebDriver\\chromedriver.exe");
		ChromeOptions options=new ChromeOptions();
		options.setBinary("D:/WebDriver/chrome-for-testing/chrome.exe");
		WebDriver d=new ChromeDriver(options);
		
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(5000);
		System.out.println(d.getCurrentUrl());
		System.out.println(d.getTitle());
		d.quit();
		
		
//		System.setProperty("webdriver.edge.driver", "D:\\Drivers\\webDrivers\\msedgedriver.exe");
//		WebDriver a=new EdgeDriver();
//		a.manage().window().maximize();
//		a.get("https://www.google.com/");
//		Thread.sleep(5000);
//		a.close();
//		
//		
//		System.setProperty("webdriver.gecko.driver", "D:\\Drivers\\webDrivers\\geckodriver.exe");
//		WebDriver b=new FirefoxDriver();
//		b.manage().window().maximize();
//		b.get("https://www.amazon.in/");
//		Thread.sleep(5000);
//		b.close();
	}

}
