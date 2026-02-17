package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Loginpage  extends  Generic{
	
	
	
	
	
	
	

	// Declaring global level access
	
	public WebDriver driver;
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));

	
	
	
	//Constructor
	
	
	public Loginpage(WebDriver driver) {
		this.driver = driver;

	PageFactory.initElements(driver, this);

	
	}

	
	
	//locating elements set variables
	
	
	@FindBy(id = "user_email")
	
	private WebElement username;
	
	
	 //Getter method return the element value
	
	public WebElement getusernmae() {
		
		
		return username;
	}
	
	
	
	
	// Password field 
	
	
	@FindBy(id = "user_password")
	
	private WebElement password;
	
	
	
	//Getter method return the element value
	
		public WebElement getpassword() {
			
			
			return password;
		}

		
		
		// Login BTN field
		
		
		@FindBy(id = "login_button")
		
		
		private WebElement loginbtn;
		
		
		//Getter method return the element value
		
			public WebElement getloginbtn() {
				
				
				return loginbtn;
			}
		
			
			
			
			
			
			
			
			//performing actions page class itself
			
			
			
			public void log() {
				
		
				
				sendykeys(username,"shihab@jethur.com");
				
				
				sendykeys(password,"Sky!Blue_2025");
				
				click(loginbtn);
				
				
			}
}
