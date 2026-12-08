package Tests;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseLibrary.BaseClass;
import POMRepository.ElementsPage;
import POMRepository.PracticeFormPage;

public class ElementsTest extends BaseClass {
	PracticeFormPage pp;
	ElementsPage ep;
	@Parameters({"browser","env"})
	@BeforeClass
	public void intializeBrowser(String browser,String env) throws IOException {
		setUp(browser, env);
		pp=new PracticeFormPage(driver);
		ep=new ElementsPage(driver);
		
	}
	
	
	
	@Test
	public void validateTextBox() {
		pp.clickOnElementsTab();
		ep.clickOntextboxSubTab();
	}
	
	

}
