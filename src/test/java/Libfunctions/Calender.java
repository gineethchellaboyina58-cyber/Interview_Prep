package Libfunctions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import CommomAction.BrowserActions;
import net.bytebuddy.agent.builder.AgentBuilder.InitializationStrategy.SelfInjection.Split;

public class Calender extends BrowserActions{
	
	public static void DOB() {
		String dob="7-october-2029";
		String[] splitdob = dob.split("-");
		String date =splitdob[0];
		String mnth =splitdob[1];
		String year =splitdob[2];
	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("gin66655@gamil.com");
	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Jin@6665");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	
	driver.findElement(By.xpath("//input[@id='search-date']")).click();
	String calyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	while(!calyear.equals(year)) {
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		calyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
	}
	String calmnth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
	while(!calmnth.equalsIgnoreCase(mnth)) {
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		calmnth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		
	}
	
	List<WebElement> td=driver.findElements(By.xpath("//table//tr/td"));
	for(WebElement element:td) {
		if(element.getText().equals(date)) {
			element.click();
		}
	}
	
	
	}
}
