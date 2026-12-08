package BaseLibrary;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import BasicUtility.ExcelReader;
import BasicUtility.PropertyReader;
import BasicUtility.Utils;

public class BaseClass implements PropertyReader,Utils,ExcelReader {
	
	String path="C:\\Users\\HP\\eclipse-workspace\\AutomationFrameWork06July\\src\\test\\resources\\Config\\configuration.properties";
	protected WebDriver driver;
	public void setUp(String browser,String env) throws IOException {
		String url="";
		if(browser.equalsIgnoreCase("chrome")) {
			 driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) {
			 driver=new EdgeDriver();
		}
		if(env.equalsIgnoreCase("qa")) {
			 url=readData(path, "QAURL");
			
		}else if(env.equalsIgnoreCase("uat")) {
			url=readData(path, "UATURL");
					
		}
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	
	
	

	@Override
	public String readData(String path, String key) throws IOException {
		FileInputStream fis=new FileInputStream(path);
		Properties p=new Properties();
		p.load(fis);
		 return p.getProperty(key);
	}
	
	public void tearDown() {
		driver.quit();
	}





	@Override
	public void clickOnEle(WebElement ele) {
		try {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();}
		catch(Exception e) {
			Actions a=new Actions(driver);
			a.click(ele).perform();
		}
		
	}





	@Override
	public String readData(String path, String sheet, int row, int col) throws IOException {
		FileInputStream fis=new FileInputStream(path);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheet(sheet);
		return sh.getRow(row).getCell(col).getStringCellValue();
	}
	
	
	public void screenshot(String filename,String screenshotname) throws IOException {
		String path=System.getProperty("user.dir");
		String dest=path+"\\"+"Screenshot"+"\\"+filename+"\\"+screenshotname+".jpeg";
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(dest));
	
	}
	
	
	
	@AfterMethod
	public void screenshotEvent(ITestResult result) throws IOException {
		String name=result.getMethod().getMethodName();
		if(result.getStatus()==ITestResult.SUCCESS) {
			screenshot("Passed",name);
		}else if(result.getStatus()==ITestResult.FAILURE) {
			screenshot("Failed",name);
		}
	}
	
	
	

}
