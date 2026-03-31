package Libfunctions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import CommomAction.BrowserActions;

public class Links extends BrowserActions {
	public static void Links_in_page() {
		
		
	   
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement link=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Sell')]")));
		link.click();	
	
	}
	

}
