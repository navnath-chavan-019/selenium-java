package handlingElementsInWebdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownList {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		d.findElement(By.xpath("//a[text()='Create New Account']")).click();
		Thread.sleep(2000);
		
		
		Select day=new Select(d.findElement(By.xpath("//select[@id='day']")));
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
		
		
		Select month=new Select(d.findElement(By.xpath("//select[@id='month']")));
		month.selectByIndex(2);
		Thread.sleep(2000);
		month.selectByValue("11");
		Thread.sleep(2000);
		month.selectByVisibleText("Jul");
		Thread.sleep(2000);
		System.out.println(month.getFirstSelectedOption().getText());
		System.out.println("---------------------------");
		List <WebElement> MonthList=month.getOptions();
		for(WebElement e:MonthList) {
			System.out.println(e.getText());
		}
		System.out.println("----------------------------------------------------");
		System.out.println();
		
		
		Select year=new Select(d.findElement(By.xpath("//select[@id='year']")));
		year.selectByIndex(17);
		Thread.sleep(2000);
		year.selectByValue("2000");
		Thread.sleep(2000);
		year.selectByVisibleText("1997");
		Thread.sleep(2000);
		System.out.println(year.getFirstSelectedOption().getText());
		System.out.println("-------------------------");
		List <WebElement> YearList=year.getOptions();
		for(WebElement e:YearList) {
			System.out.println(e.getText());
		}
		System.out.println("----------------------------------------------------");
		
		
		
		d.close();
	}

}
