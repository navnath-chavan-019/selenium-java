package handlingAlerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlerts {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(3000);
		d.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		Thread.sleep(2000);
		
		Alert al=d.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		Thread.sleep(2000);
		
		
		d.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[text()='click the button to display a confirm box ']")).click();
		Thread.sleep(2000);
		System.out.println(al.getText());
		al.accept();
		System.out.println(d.getPageSource().contains("You pressed Ok"));
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[text()='click the button to display a confirm box ']")).click();
		Thread.sleep(2000);
		System.out.println(al.getText());
		al.dismiss();
		System.out.println(d.getPageSource().contains("You Pressed Cancel"));
		Thread.sleep(2000);
		
		
		d.close();
	}

}
