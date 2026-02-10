package TestCase;

import org.testng.annotations.Test;

import PageObjects.PTS_Page;

public class TC002_StartTest extends TC001_Login{

	//WebDriver driver;
	
	@Test 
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
