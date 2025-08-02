package cucumberJUNIT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HeroSD {
WebDriver driver;
	@Given("user in login page")
	public void user_in_login_page() {
		driver = new ChromeDriver();
	    driver.get("https://the-internet.herokuapp.com/login");
	}

	@When("input name and password")
	public void input_name_and_password() {
		driver.findElement(By.id("username")).sendKeys("khkd");
	    driver.findElement(By.id("password")).sendKeys("11331456");
	}

	@And("click")
	public void click() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("message displayed")
	public void message_displayed() throws InterruptedException {
		Thread.sleep(3000);
		   driver.quit();
	}

}
