package PageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PTS_Page extends BasePage{

	public PTS_Page (WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//button[text()='Prelims Test Series']")
	WebElement PTS_Tab;
	
	@FindBy(xpath="(//a[text()='Continue'])[1]")
	WebElement Package_Status;
	
	@FindBy(xpath="(//a[normalize-space()='Start Test'])[1]")
	WebElement StartTest;
	
	@FindBy(xpath="//div[@class='instructions']")
	WebElement MoveCursor;
	
	@FindBy(xpath="//button[text()='English']")
	WebElement LangPopup;
	
	@FindBy (xpath="//div[@class='instructions']")
	WebElement Instructionclick;
	
	@FindBy(xpath="//button[text()='I Agree']")
	WebElement Agree;
	
	@FindBy(xpath="//div[@class='mcq answered d-flex align-items-center mt-4']")
	WebElement OptionA;
	
	
	public void PTS_Tab1() {
		PTS_Tab.click();
	}
	
	public void Package_Status1() {
		Package_Status.click();
	}
	
	public void StartTest() {
	    try {
	        if (StartTest.isDisplayed()) {
	            StartTest.click();
	        }
	    } catch (NoSuchElementException e) {
	    	  Actions actions = new Actions(driver);
	    	    actions.moveToElement(StartTest).perform();
	    	    StartTest.click();
	    }
	}
	
	public void chatgpt() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  // Wait for instruction scrollable area
        WebElement instructionBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='instructions']")
                )
        );

        // Scroll inside instruction box to bottom
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollTop = arguments[0].scrollHeight",
                instructionBox
        );

        // Wait until Agree button becomes enabled
        WebElement agreeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='I Agree']")
                )
        );

        // Click Agree
        agreeButton.click();
    }

	}
	

	


