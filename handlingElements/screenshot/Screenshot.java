package screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Screenshot {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(3000);
		
		d.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
		Thread.sleep(2000);
		
		d.switchTo().frame(1);
		d.switchTo().frame(0);
		d.findElement(By.xpath("//div[@class='col-xs-6 col-xs-offset-5']/input")).sendKeys("Handling Iframes");
		Thread.sleep(2000);
		
		File scrn=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scrn, new File("C:\\Users\\nav9c\\eclipse-workspace\\Automation\\screenshots\\screenshot.png"));
		
		Thread.sleep(2000);
		d.close();
		
	}
}
