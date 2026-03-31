package Libfunctions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import CommomAction.BrowserActions;

public class DropDD extends BrowserActions{
	public static void selectdropdown() {
	WebElement	selectelement=driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
	Select sc = new Select(selectelement);
	sc.selectByIndex(2);
		
	}
	

}