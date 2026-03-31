package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.Alerts;

public class AlertsTest extends Alerts{
	@Test
	public static void alertrun() {
		BrowserActions.openBsr("https://rahulshettyacademy.com/AutomationPractice/");
		Alerts.Alertmethod();
	}

}
