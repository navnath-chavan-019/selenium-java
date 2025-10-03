package testngHandlingKeyboardActions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingLinks {
	
	@Test
	public void mouseHover() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\drivers\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		
		d.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		List<WebElement>links=d.findElements(By.tagName("a"));
		System.out.println(links.size());
		for(WebElement e:links){
			System.out.println(e.getText());
		}
		
		Thread.sleep(2000);
		d.close();
		
	}
}
