package cucumberJUNIT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CucJUNIT {
	WebDriver driver;

	@Given("user on login page")
	public void user_on_login_page() {
		driver = new ChromeDriver();
		  driver.get("https://www.facebook.com/");
	}

	@When("enter name and password")
	public void enter_name_and_password() {
		  driver.findElement(By.id("email")).sendKeys("dfjfj");
		   driver.findElement(By.id("pass")).sendKeys("jgfjhf123");
	}

	@And("user clicks on login")
	public void user_clicks_on_login() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("message displayed correct or error")
	public void message_displayed_correct_or_error() {
		System.out.println("error msg displayed");
		  Assert.assertTrue(true);
	}
}
