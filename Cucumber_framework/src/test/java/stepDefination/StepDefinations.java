package stepDefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinations {
	WebDriver driver;
	String Exp_Id="";
	@Given("user navigate url {string} in a browser")
	public void user_navigate_url_in_a_browser(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}

	@When("user enter username as {string}")
	public void user_enter_username_as(String username) {
		driver.findElement(By.name("txtUsername")).sendKeys(username);

	}

	@When("user enter password as {string}")
	public void user_enter_password_as(String password) {
		driver.findElement(By.name("txtPassword")).sendKeys(password);
	}

	@When("user click on login button")
	public void user_click_on_login_button() throws Throwable {
		driver.findElement(By.name("Submit")).click();
		Thread.sleep(2000);
	}

	@Then("user should login successfully")
	public void user_should_login_successfully() {
		String expected = "dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(expected)) {
			Reporter.log("Login Successfull",true);
		}else {
			String error_message = driver.findElement(By.id("spanMessage")).getText();
			Reporter.log(error_message,true);
		}
	}

	@When("user should logout Application")
	public void user_should_logout_Application() {
		driver.quit();
	}

	@Then("Navigate to Add Employee page")
	public void navigate_to_Add_Employee_page() {
		driver.findElement(By.xpath("//a[@id='menu_pim_viewPimModule']")).click();
		driver.findElement(By.xpath("//input[@id='btnAdd']")).click();
	}

	@When("user enter fname using {string}")
	public void user_enter_fname_using(String fname) {
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys(fname);
	}

	@When("user enter mname using {string}")
	public void user_enter_mname_using(String mname) {
		driver.findElement(By.xpath("//input[@id='middleName']")).sendKeys(mname);
	}

	@When("user enter lname using {string}")
	public void user_enter_lname_using(String lname) {
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(lname);
	}

	@When("user capture empid")
	public void user_capture_empid() {
		Exp_Id = driver.findElement(By.xpath("//input[@id='employeeId']")).getAttribute("value");
	}

	@When("user click Save button")
	public void user_click_Save_button() {
		driver.findElement(By.xpath("//input[@id='btnSave']")).click();
	}

	@Then("validate empid in table")
	public void validate_empid_in_table() {
		driver.findElement(By.xpath("//a[@id='menu_pim_viewEmployeeList']")).click();
		driver.findElement(By.xpath("//input[@id='empsearch_id']")).sendKeys(Exp_Id);
		driver.findElement(By.xpath("//input[@id='searchBtn']")).click();
		WebElement emptable =  driver.findElement(By.id("resultTable"));
		List<WebElement> rows = emptable.findElements(By.tagName("tr"));
		boolean flag = false;
		for(int i=1;i<rows.size();i++)
		{
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			if(cols.get(1).getText().equals(Exp_Id))
			{
				flag = true;
				break;
			}
		}
		if(flag)
		{
			Reporter.log("Add Employee Success",true);
		}else
		{
			Reporter.log("Add Employee UnSuccess",true);
		}

	}
}
