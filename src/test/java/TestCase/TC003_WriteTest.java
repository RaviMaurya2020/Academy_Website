package TestCase;

import org.testng.annotations.Test;

import PageObjects.Test_Page;

public class TC003_WriteTest extends TC001_Login {

//	WebDriver driver;
	@Test
	void writeTest() throws InterruptedException {
		Test_Page tp = new Test_Page(driver);
		tp.SelectOption1();
		Thread.sleep(2000);

		tp.Submit();
		tp.confirmSubmit();
		tp.Feedback();
		Thread.sleep(2000);
		//tp.CloseTest();
		

	}
}
