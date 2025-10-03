package synchronisation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ExplicitWait1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		d.findElement(By.xpath("//a[text()='Create New Account']")).click();
		Thread.sleep(2000);
		
		
		Select day=new Select(d.findElement(By.xpath("//select[@id='day']")));
		Thread.sleep(2000);
		day.selectByIndex(10);
		Thread.sleep(2000);
		day.selectByValue("5");
		Thread.sleep(2000);
		day.selectByVisibleText("3");
		Thread.sleep(2000);
		System.out.println(day.getFirstSelectedOption().getText());
		System.out.println("------------------------");
		List <WebElement> DayList=day.getOptions();
		for(WebElement e:DayList) {
			System.out.println(e.getText());
		}
		System.out.println("----------------------------------------------------");
		System.out.println();
		
		d.close();

	}

}
