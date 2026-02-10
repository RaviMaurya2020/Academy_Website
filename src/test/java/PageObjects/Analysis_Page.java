package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Analysis_Page extends BasePage{

	
	public Analysis_Page(WebDriver driver) {
		super(driver);	
	}
	
	@FindBy ( xpath="//button[@class='btn btn-primary btns_analysis mb-2']")
	WebElement TaketoAnalysis;
	
	@FindBy (xpath="//button[text()='Question based analysis']")
	WebElement QuesAnalysis;
	
	@FindBy (xpath="//button[text()='Analytics']")
	WebElement AnalyticsTab;
	
	@FindBy (xpath="//button[text()='Back to Test']")
	WebElement BackToTest;
	
	public void TaketoAnalysis() {
		TaketoAnalysis.click();
	}
	
	public void QuesAnalysis() {
		QuesAnalysis.click();
	}

	public void Scroll() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
	}
	
	public void Scrollup() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(document.body.scrollHeight, 0);");

	}
	
	public void AnalyticsTab() {
		AnalyticsTab.click();
	}
	
	public void BackToTest() {
		BackToTest.click();
	}
	
	public void QuitBrowser() {
		driver.quit();
	}
	
	
}
