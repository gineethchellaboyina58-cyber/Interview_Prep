package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.MouseActions;

public class MouseActionTest extends MouseActions {
	
	@Test
	public static void actionrun() {
		BrowserActions.openBsr("https://rahulshettyacademy.com/AutomationPractice/");
		MouseActions.Actionclass();
	}
}
