package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.Iframe;

public class Iframe_test extends Iframe{
	@Test
	public static void Ifram_run() throws Throwable {
		BrowserActions.openBsr("https://rahulshettyacademy.com/AutomationPractice/");
		iframe();
	}

}
