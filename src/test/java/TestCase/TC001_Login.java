package TestCase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;

import PageObjects.LoginPage;




public class TC001_Login   {

	protected static WebDriver driver;
	
	@BeforeSuite
	public void setup() throws InterruptedException {
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get("https://academy.forumias.com/");
	//	driver.get("https://stagacademy.forumias.com/auth_user?token=gAAAAABndjFeoDpk39O3Gc5sAMdNxymo0Pf7AbsHCM5ZkUMiHKIPV5BLkKV9J0sX0AhylEwrJ8L18Byo7fYTbcDQ9Fyw-7_yyw==");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
		LoginPage lp1= new LoginPage(driver);
		lp1.LoginClick1();
		lp1.LoginEmail1();
		lp1.LoginRadioButton1();
		lp1.LoginPwd1();
		lp1.SubmitLogin1();
		lp1.TakemetoAcademy1();
		Thread.sleep(2000);
		lp1.Sidemenubar1();
		lp1.MyCourses1();
		lp1.SwitchTab();
		
//		PTS_Page pts= new PTS_Page(driver);
//		pts.PTS_Tab1();
//		Thread.sleep(2000);
//		pts.Package_Status1();
//		Thread.sleep(4000);
//		pts.StartTest();
//		Thread.sleep(2000);
//		pts.chatgpt();
//		Thread.sleep(2000);
//		
//		Test_Page tp= new Test_Page(driver);
//		
//		tp.SelectOption1();
//		tp.SelectOption2();
//		Thread.sleep(2000);
//		tp.SelectOption3();
//		tp.SelectOption4();
		

		
		
	
	
		
	}
}
