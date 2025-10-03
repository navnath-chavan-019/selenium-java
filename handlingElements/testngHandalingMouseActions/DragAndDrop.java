package testngHandalingMouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DragAndDrop {
	
	WebDriver d;
	
	@Test
	public void dragAndDrop() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://jqueryui.com/droppable/");
		Thread.sleep(2000);
		
		Actions a=new Actions(d);
		d.switchTo().frame(0);
		a.dragAndDrop(d.findElement(By.xpath("//div[@id='draggable']")), d.findElement(By.xpath("//div[@id='droppable']"))).perform();
		Thread.sleep(2000);
		
		d.close();
		
	}

}
