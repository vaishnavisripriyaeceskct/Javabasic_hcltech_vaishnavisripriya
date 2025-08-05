package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	WebDriver driver;
	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\janani.rs\\eclipse-workspace\\cucumberpro\\edge\\msedgedriver.exe");
        driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
	}
 
	@When("the user enters valid information")
	public void the_user_enters_valid_information() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.print("Entered valid datas");
	}
	@Then("the user should navigate to the products page")
	public void the_user_should_navigate_to_the_products_page() {
		System.out.print("Navigate to the next page");
	}

}
