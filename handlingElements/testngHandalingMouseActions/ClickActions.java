package testngHandalingMouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ClickActions {
	WebDriver d;
	@Test
	public void mouseActions() throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "D:\\Drivers\\webDrivers\\msedgedriver.exe");
		d=new EdgeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		Actions a=new Actions(d);
		
		//d.findElement(By.xpath("//a[text()='Create New Account']")).click(); //by .click(); method
		//a.click(d.findElement(By.xpath("//a[text()='Create New Account']"))).perform();
		//by Actions class a.click(---).perform(); method
		Thread.sleep(2000);
		
		//a.doubleClick(d.findElement(By.xpath("//a[text()='Create New Account']"))).perform(); //for double click
		a.contextClick(d.findElement(By.xpath("//button[@name='login']"))).perform(); //for right click
		
		Thread.sleep(3000);
		
		d.close();
		
	}

}
