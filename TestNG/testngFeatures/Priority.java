package testngFeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Priority {
	
WebDriver d;
	
	@BeforeMethod
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
	}
	
	@AfterMethod
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(2000);
		d.quit();
	}
	
	@Test(priority = 4)
	public void facebook() throws InterruptedException {
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		System.out.println(d.getTitle());
	}
	
	@Test(priority = 2)
	public void selenium() throws InterruptedException {
		d.get("https://www.selenium.dev/");
		Thread.sleep(2000);
		System.out.println(d.getTitle());
	}
	
	@Test(priority = 1)
	public void orangeHRM() throws InterruptedException {
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		System.out.println(d.getTitle());
	}
	
	@Test(priority = 3)
	public void openCart() throws InterruptedException {
		d.get("https://www.opencart.com/");
		Thread.sleep(2000);
		System.out.println(d.getTitle());
	}

}

//if we don't provide priority then it will execute as alphabetical order.
//after giving priority it will execute by priority.
//ever negative value (example= -3,-2, -1, etc.) also can be given as priority.
//tests will be execute as in (-3, -2, -1, 0, 1, 2, 3) this manner.
