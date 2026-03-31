package TestRunner;

import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.Links;

public class Links_test extends Links{
	@Test
	public static void links() {
		BrowserActions.openBsr("https://www.amazon.in/");
		Links.Links_in_page();
	}

}
