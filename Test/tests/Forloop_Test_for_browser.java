package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;

public class Forloop_Test_for_browser {
	public static void main(String[] args) throws InterruptedException {
		for(int i=0; i<=5; i++) {
			
			/*System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
			ChromeOptions copt=new ChromeOptions();
			WebDriver d=new ChromeDriver();
			copt.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(copt);*/
			
//			System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
			WebDriver d=new ChromeDriver();
			d.manage().window().maximize();
			
			d.get("https://www.google.com/");
			Thread.sleep(5000);
			d.findElement(By.name("q")).sendKeys("Code with harry");
			Thread.sleep(2000);
			d.findElement(By.name("q")).sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			System.out.println("Here we go...");
			d.quit();
		}
	}

}
