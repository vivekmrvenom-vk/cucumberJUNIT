package cucumberJUNIT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeSD {
WebDriver driver;
@Given("in login page")
public void in_login_page() {
	   driver = new ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}

@When("invalid name and password")
public void invalid_name_and_password() {
	  driver.findElement(By.name("username")).sendKeys("yyghuhkih");
	    driver.findElement(By.name("password")).sendKeys("dak123");
}

@And("click button")
public void click_button() {
	  driver.findElement(By.xpath("//button[@type='submit']")).click();
}

@Then("error message")
public void error_message() throws InterruptedException {
	Thread.sleep(3000);
    driver.quit();
}

}
