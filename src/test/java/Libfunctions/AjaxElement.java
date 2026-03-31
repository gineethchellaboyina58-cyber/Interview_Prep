package Libfunctions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import CommomAction.BrowserActions;

public class AjaxElement extends BrowserActions {
	public static void Ajaxmethod(String Enterdata,String Givendata) {
		//https://www.olx.in/
		//input[@type='text']
		//ul[@role='listbox']/li
		WebElement textbox =driver.findElement(By.xpath("//input[@id='autocomplete']"));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait1.until(ExpectedConditions.elementToBeClickable(textbox));
		textbox.click();
		driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys(Enterdata);
		
		
		List<WebElement> listitems =driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		
			
		
		
		for(WebElement element : listitems) {
			System.out.println(element.getText());
			
			if(element.getText().equalsIgnoreCase(Givendata)) {
				element.click();
			}
		}
		
		
	}

}
