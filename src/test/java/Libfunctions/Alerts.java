package Libfunctions;

import org.openqa.selenium.By;

import CommomAction.BrowserActions;

public class Alerts extends BrowserActions{
	public static void Alertmethod() {
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Jin_17");
		driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
		
		String	alerttxt=driver.switchTo().alert().getText();
		System.out.println(alerttxt);
		
		
		
	}

}
