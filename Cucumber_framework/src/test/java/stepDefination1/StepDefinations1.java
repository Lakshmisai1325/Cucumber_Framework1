package stepDefination1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinations1 {
	WebDriver driver;

	@Given("user enter url {string} in a browser")
	public void user_enter_url_in_a_browser(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}

	@When("user should click On Register")
	public void user_should_click_On_Register() {
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
	}

	@When("user enter Name as {string}")
	public void user_enter_Name_as(String name) {
		driver.findElement(By.name("name")).sendKeys(name);
	}

	@When("user enter ContactNumber as {string}")
	public void user_enter_ContactNumber_as(String contactNumber) {
		driver.findElement(By.xpath("//input[@id='contact']")).sendKeys(contactNumber);
	}

	@When("user enter Email as {string}")
	public void user_enter_Email_as(String email) {
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(email);
	}

	@When("user enter Password as {string}")
	public void user_enter_Password_as(String pass) {
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys(pass);
	}

	@When("user enter Gender as {string}")
	public void user_enter_Gender_as(String gender) {
		driver.findElement(By.xpath("//select[@name='gender']")).sendKeys(gender);
	}

	@When("user enter DateOfBirth as {string}")
	public void user_enter_DateOfBirth_as(String dob) {
		driver.findElement(By.xpath("//input[@id='popupDatepicker']")).sendKeys(dob);;
	}

	@When("user should Click on CheckBox")
	public void user_should_Click_on_CheckBox() {
		driver.findElement(By.xpath("//input[@id='flexCheckChecked']")).click();
	}

	@When("user should Click on Register button")
	public void user_should_Click_on_Register_button() {
		driver.findElement(By.xpath("//input[@name='submit']")).click();
	}

	@Then("user Should Register successfull")
	public void user_Should_Register_successfull() {
		String msg = driver.findElement(By.xpath("//h4[1]")).getText();
		Reporter.log(msg,true);

	}

	@When("user enter Email {string}")
	public void user_enter_Email(String email) {
		driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys(email);
	}

	@When("user enter password {string}")
	public void user_enter_password(String password) {
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
	}

	@When("user should click on SignIn")
	public void user_should_click_on_SignIn() {
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
	}

	@Then("user should Login Successfully")
	public void user_should_Login_Successfully() {
		String Expected = "user";
		String Actual =driver.getCurrentUrl();
		if(Actual.contains(Expected)) {
			Reporter.log("Login Successfull",true);
		}else {
			//capture errorMessage
			String error_message = driver.findElement(By.xpath("//body/div/div/div/div[1]")).getText();
			Reporter.log(error_message,true);
		}
	}

	@When("user Logout application")
	public void user_Logout_application() {
		driver.quit();
	}

}
