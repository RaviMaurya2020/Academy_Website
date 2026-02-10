package TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import PageObjects.PTS_Page;

public class TC001_StartTest {

	WebDriver driver;
	
	@Test (priority=2)
	public void StartTest() throws InterruptedException {
		PTS_Page pts= new PTS_Page(driver);
		pts.PTS_Tab1();
		Thread.sleep(2000);
		pts.Package_Status1();
		Thread.sleep(4000);
		pts.StartTest();
		Thread.sleep(2000);
		pts.chatgpt();
	}
}
