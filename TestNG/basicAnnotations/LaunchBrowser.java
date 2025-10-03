package basicAnnotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LaunchBrowser {
	
	WebDriver d;
	
	@BeforeMethod
	public void launchBrowser() {
		System.setProperty("webdriver.edge.driver", "D:\\Drivers\\webDrivers\\msedgedriver.exe");
		d=new EdgeDriver();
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
