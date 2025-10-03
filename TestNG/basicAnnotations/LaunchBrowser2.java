package basicAnnotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LaunchBrowser2 {
	
	WebDriver d;
	
	@BeforeMethod
	public void launchBrowser() {
		
		
		
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(opt);
		d.manage().window().maximize();
	}
	
	@Test
	public void facebook() throws InterruptedException {
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		System.out.println(d.getTitle());
	}
	
	@AfterMethod
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(2000);
		d.quit();
	}
	
}
