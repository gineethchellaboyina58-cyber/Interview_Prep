package Libfunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import CommomAction.BrowserActions;

public class MouseActions extends BrowserActions{
	public static void Actionclass() {
		WebElement mousehover=driver.findElement(By.xpath("//button[@id='mousehover']"));
		Actions ac = new Actions(driver);
		ac.moveToElement(mousehover);
		ac.build().perform();
		
		WebElement tap = driver.findElement(By.xpath("//a[normalize-space()='Top']"));
		
		ac.contextClick(tap);
		ac.build().perform();
		
		
	}

}
