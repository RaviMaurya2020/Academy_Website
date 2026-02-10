package TestCase;

import org.testng.annotations.Test;

import PageObjects.Analysis_Page;

public class TC004_Analysis extends TC001_Login {

	@Test
	public void Analysis() throws InterruptedException {
		Analysis_Page ap = new Analysis_Page(driver);
		Thread.sleep(3000);
		ap.TaketoAnalysis();
		Thread.sleep(2000);
		ap.Scroll();
		Thread.sleep(1000);
		ap.QuesAnalysis();
		Thread.sleep(3000);
		ap.Scroll();
		Thread.sleep(3000);
		ap.AnalyticsTab();
		Thread.sleep(3000);
		ap.BackToTest();
		Thread.sleep(3000);
		ap.QuitBrowser();

	}
}