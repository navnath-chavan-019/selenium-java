package synchronisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Drivers\\webDrivers\\chromedriver.exe");
		WebDriver w=new ChromeDriver();
		w.manage().window().maximize();
		w.get("https://www.facebook.com/");
		
		WebDriverWait wt=new WebDriverWait(w, Duration.ofSeconds(10));
		//This is syntax of Explicit wait 2nd type.
		/*wt.until(ExpectedCondition.visibilityOf(Obj.findelemet(By.AnyMethod("----"))));
		is mandatory for every finding element.*/
		
		wt.until(ExpectedConditions.visibilityOf(w.findElement(By.id("email"))));
		w.findElement(By.id("email")).sendKeys("c.navnath1997@gmail.com");
		
		wt.until(ExpectedConditions.visibilityOf(w.findElement(By.id("pass"))));
		w.findElement(By.id("pass")).sendKeys("1234567890");
		
		wt.until(ExpectedConditions.visibilityOf(w.findElement(By.name("login"))));
		w.findElement(By.name("login")).click();
		
		w.close();
	}

}
