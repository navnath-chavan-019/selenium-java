package handlingMultipleWindows;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandlingMultipleWindows {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		System.out.println(d.getWindowHandle());
		d.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		Thread.sleep(10000);
		
		
		Set <String> handles=d.getWindowHandles();
		System.out.println(handles);
		
		Iterator <String> itr=handles.iterator();
		String mainWindow=itr.next();
		String childWindow=itr.next();
		
		d.switchTo().window(childWindow);
		Thread.sleep(2000);
		d.findElement(By.xpath("/html/body/nav/div/div/div[2]/ul/li[1]/a/button")).click();
		Thread.sleep(5000);
		
		d.switchTo().window(mainWindow);
		Thread.sleep(2000);
		d.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();
		Thread.sleep(2000);
		
		d.switchTo().window(childWindow);
		Thread.sleep(2000);
		d.findElement(By.xpath("//a[@title='Accept Cookies']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//html/body/footer/div/div/div/div[3]/div/ul/li[1]/a/div/img")).click();
		Thread.sleep(5000);
		
		d.quit();
	}

}
