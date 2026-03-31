package Libfunctions;

import java.awt.Window;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import CommomAction.BrowserActions;

public class Iframe extends BrowserActions{
//	static JavascriptExecutor je = (JavascriptExecutor)driver;
//	static TakesScreenshot ts = (TakesScreenshot)driver;
	public static void iframe() throws Throwable {
		//scroll upto below element
		WebElement element = driver.findElement(By.xpath("//legend[text()='iFrame Example']"));
		JavascriptExecutor je = (JavascriptExecutor)driver;
		je.executeScript("arguments[0].scrollIntoView()",element);
		
		//switch to frame
		WebElement switchele = driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
		driver.switchTo().frame(switchele);
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		
		//then switch to parent frame
		driver.switchTo().parentFrame();
		WebElement ele2 = driver.findElement(By.xpath("//button[text()='Home']"));
		je.executeScript("arguments[0].scrollIntoView()",ele2);
		
		//take SS
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File trt = new File("D:\\InterviewTopics_SS\\practice.png");
		FileUtils.copyFile(src, trt);
		
		//ss for particular element
		 WebElement ele=driver.findElement(By.xpath("//img[@class='logoClass']"));
		 File src2 =ele.getScreenshotAs(OutputType.FILE);
		 File trt2 = new File("D:\\InterviewTopics_SS\\eleimg.png");
		 FileUtils.copyFile(src2, trt2);
		
		
		
		
		
	}

}
