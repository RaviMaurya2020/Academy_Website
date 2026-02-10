package PageObjects;

//import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test_Page extends BasePage{

	public Test_Page (WebDriver driver) {
		super(driver);
	}
	//WebDriverWait wait;
	@FindBy (xpath="//div[@class='mcq d-flex align-items-center mt-4']")
	WebElement SelectA;
	
	@FindBy (xpath="(//div[@class='mcq d-flex align-items-center'])[1]")
	WebElement SelectB;
	
	@FindBy (xpath="(//div[@class='mcq d-flex align-items-center'])[2]")
	WebElement SelectC;
	
	@FindBy (xpath="(//div[@class='mcq d-flex align-items-center'])[3]")
	WebElement SelectD;
	
	@FindBy (xpath="(//button[@class='  next_q1 order-md-4 order-sm-4 order-xs-4'])")
	WebElement NextButton;
	
	@FindBy (xpath="//button[text()='Submit Test']")
	WebElement Submit;
	
	@FindBy (xpath="//button[text()='Yes']")
	WebElement confirmSubmit;
	
	@FindBy (xpath="//a[text()='Submit']")
	WebElement Feedback;
	
	@FindBy ( xpath="//button[@class='close_anlysis']")
	WebElement CloseTest;

	public void SelectOption1() throws InterruptedException {
		SelectA.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);
		//NextButton.click();
	//	JavascriptExecutor js1 = (JavascriptExecutor) driver;
	//	js1.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	
	public void NextButton() {
		NextButton.click();
	}
	
	public void SelectOption2() {
		SelectB.click();
		NextButton.click();
		
	}
	
	public void SelectOption3() {
		SelectC.click();
		NextButton.click();
		
	}
	
	public void SelectOption4() {
		SelectD.click();
		NextButton.click();
		
	}
	public void Scroll() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	
	public void Submit() {
		Submit.click();
	}
	
	public void confirmSubmit() {
		confirmSubmit.click();
	}
	
	public void Feedback() {
		Feedback.click();
	}
	
	public void CloseTest() {
		CloseTest.click();
	}
	

	
	
	



	

	
	




	
	



	
	
	
	
}
