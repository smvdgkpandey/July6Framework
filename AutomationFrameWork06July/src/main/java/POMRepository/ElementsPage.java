package POMRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLibrary.BaseClass;

public class ElementsPage extends BaseClass{
	
	public ElementsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//a[text()='text box'")
	private WebElement testBoxSubTab;
	
	
	public void clickOntextboxSubTab() {
		clickOnEle(testBoxSubTab);
	}
	
	
	

}
