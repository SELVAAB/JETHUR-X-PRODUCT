package com.stepdefinition;

import org.openqa.selenium.WebDriver;

import com.hook.Hooks;
import com.pages.Deletepage;
import com.pages.Editpage;
import com.pages.Editpage1;
import com.pages.Loginpage;
import com.pages.Organisationchart;
import com.pages.Usercreatepage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step {
	
	public  WebDriver driver = Hooks.driver;
	
	
	Loginpage page;
	Editpage page1;
	Usercreatepage Create;
	
	Editpage1 edit;
	
	Deletepage delete;
	
	Organisationchart chart;
	@Given("the user has logged in with valid credentials")
	public void the_user_has_logged_in_with_valid_credentials() {
	   
		
		Loginpage page=new Loginpage(driver);
		
		page.log();
		
		
		
	}

	
	
	@When("the user lands on the organization strategic profile page")
	public void the_user_lands_on_the_organization_strategic_profile_page() throws InterruptedException {
	   
		Usercreatepage Create=new Usercreatepage(driver);
		
		Create.create();
		
		
		Editpage page1= new Editpage(driver);
		
		page1.edituser();
		
		
	}

	@Then("the user clicks the {string} module and selects the {string} option")
	public void the_user_clicks_the_module_and_selects_the_option(String string, String string2) throws InterruptedException {
	    
		//Editpage1 edit=new Editpage1(driver);
		
		//edit.edit();
		
		Deletepage delete=new Deletepage(driver);
		
		delete.deletefunction();
		
		Organisationchart chart= new Organisationchart(driver);
		
		chart.HamburgerMenu();
	}

	
	@Then("the user is redirected to the Users home page")
	public void the_user_is_redirected_to_the_users_home_page() {
	    
	}

	@Then("the user creates a new user using the {string} option")
	public void the_user_creates_a_new_user_using_the_option(String string) {
	    
	}

	@Then("the user verifies the created user details in the overview page")
	public void the_user_verifies_the_created_user_details_in_the_overview_page() {
	   
	}

	@Then("the user edits the existing user details in the update user side sheet")
	public void the_user_edits_the_existing_user_details_in_the_update_user_side_sheet() {
	   
	}

	@Then("the user deletes the existing user from the users list page")
	public void the_user_deletes_the_existing_user_from_the_users_list_page() {
	  
	}




}
