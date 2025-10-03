package screenshot;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ScreenshotWithTimeFormat {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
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
		
		Date dt=new Date();
		DateFormat df=new SimpleDateFormat("dd-MM-YYYY-mm-ss");
		System.out.println(df.format(dt));
		
		File scrn=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scrn, new File("D:\\EclipseScreenshot\\Screenshot" +df.format(dt)+ ".png"));
		
		Thread.sleep(2000);
		d.close();
		
	}
}
