package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.DropDD;


public class Dropdownlist extends DropDD {
	@Test
	public static void DD_Test() {
		BrowserActions.openBsr("https://rahulshettyacademy.com/AutomationPractice/");
		DropDD.selectdropdown();
		
	}

}
