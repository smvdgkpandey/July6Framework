package POMRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLibrary.BaseClass;

public class PracticeFormPage extends BaseClass {
	
	public PracticeFormPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//button[@data-target=\"#elements\"]")
	private WebElement elementsTab;
	
	@FindBy(xpath="//button[@data-target=\"#alerts\"]")
	private WebElement alertsTab;
	
	@FindBy(xpath="//button[@data-target=\"#widget\"]")
	private WebElement widgetsTab;
	
	@FindBy(xpath="//button[@data-target=\"#interations\"]")
	private WebElement interactionsTab;
	
	
	
	
	public void clickOnElementsTab() {
		clickOnEle(elementsTab);
	}
	
	
	public void clickOnalertsTab() {
		clickOnEle(alertsTab);
	}
	
	
	public void clickOnwidgetsTab() {
		clickOnEle(widgetsTab);
	}
	
	
	
	public void clickOninteractionsTab() {
		clickOnEle(interactionsTab);
	}
	
	
	
	

}
