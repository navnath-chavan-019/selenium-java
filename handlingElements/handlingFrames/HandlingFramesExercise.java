package handlingFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandlingFramesExercise {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
		
		d.switchTo().frame(1);
		d.switchTo().frame(0);
		
		d.findElement(By.xpath("//div[@class='col-xs-6 col-xs-offset-5']/input")).sendKeys("1234567890");
		Thread.sleep(2000);
		d.close();
	}

}
