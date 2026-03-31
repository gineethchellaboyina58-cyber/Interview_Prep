package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.Calender;

public class Calender_test extends Calender{
	@Test
	public static void calrun() {
		BrowserActions.openBsr("https://flights.qedgetech.com/");
		Calender.DOB();
	}

}
