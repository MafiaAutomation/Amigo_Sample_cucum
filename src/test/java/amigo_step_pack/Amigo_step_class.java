package amigo_step_pack;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class Amigo_step_class {

	@Given("^Launch URL$")
	public void launch_URL() throws Throwable {
	    
		// System setup code
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\Mafia Rahman\\OneDrive\\Documents\\My QA Class-Final\\3rd and 4th-jointCLASS-JAVA-API-SELENIUM\\driver\\chrome_proxy.exe");
		
		// Security allow setup code
		ChromeOptions chrome = new ChromeOptions();
		chrome.addArguments("--remote-allow-origins=*");
		
		// Create Object of the WebDriver
		WebDriver driver = new ChromeDriver();
		
		// Launch URL
		driver.get("https://www.dell.com/en-us");
		
		// Apply waits
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

	}

	@When("^Click login$")
	public void click_login() throws Throwable {
	    
	}

	@Then("^Enter Username$")
	public void enter_Username() throws Throwable {
	    
	}

	@Then("^Enter Password$")
	public void enter_Password() throws Throwable {
	    
	}

	@Then("^Verify User can login$")
	public void verify_User_can_login() throws Throwable {
	    
	}
	
}


