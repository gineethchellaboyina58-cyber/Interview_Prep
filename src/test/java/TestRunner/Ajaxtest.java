package TestRunner;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import CommomAction.BrowserActions;
import Libfunctions.AjaxElement;

public class Ajaxtest extends AjaxElement{
	@Parameters({"url","enterdata","givenitem"})
	@Test
	public static void AjaxTestcase(String url, String enterdata , String givenitem) {
		BrowserActions.openBsr(url);
		AjaxElement.Ajaxmethod(enterdata, givenitem);
		
	}

}
