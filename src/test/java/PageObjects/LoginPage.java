package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath= "//a[@class='logon']")
	WebElement LoginClick;
	
	@FindBy (xpath= "//input[@placeholder='Email/Phone']")
	WebElement LoginEmail;
	
	@FindBy (xpath= "//label[text()='Login using password']")
	WebElement LoginRadioButton;
	
	@FindBy (xpath= "//input[@placeholder='Enter Password*']")
	WebElement LoginPwd;
	
	@FindBy (xpath= "//button[text()='Login']")
	WebElement SubmitLogin;
	
	@FindBy (xpath= "//a[text()='Take me to Academy! ']")
	WebElement TakemetoAcademy;
	
	@FindBy (xpath= "(//a[@class='my_profile'])[2]")
	WebElement Sidemenubar;
	
	@FindBy (xpath= "(//a[text()='My Courses'])[1]")
	WebElement MyCourses;
	

	
	
	public void LoginClick1() {
		LoginClick.click();
	}
	
	public void LoginEmail1() {
		LoginEmail.sendKeys("9650988203");
	}
	
	public void LoginRadioButton1() {
		LoginRadioButton.click();
	}
	
	public void LoginPwd1() {
		LoginPwd.sendKeys("7499242065");
	}
	
	public void SubmitLogin1() {
		SubmitLogin.click();
	}
	
	public void TakemetoAcademy1() {
		TakemetoAcademy.click();
	}
	
	public void Sidemenubar1() {
		Sidemenubar.click();
	}
	
	public void MyCourses1() {
		MyCourses.click();
	}
	
	
	
}
