package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	@Given("the website is loaded")
	public void the_website_is_loaded() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("The website is loaded");
	}

	@When("user types username and password")
	public void user_types_username_and_password() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("The username and password is typed");
	}

	@And("click on login button")
	public void click_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("Login succesfull");
	}

	@Then("page redirects to homepage")
	public void page_redirects_to_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("Homepage opened");
	}

}
