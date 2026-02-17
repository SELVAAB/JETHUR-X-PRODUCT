package com.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Usercreatepage extends  Generic {
	
	
	
	// Declaring global level access
	
		public WebDriver driver;
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));

		
		
		
		//Constructor
		
		
		public Usercreatepage(WebDriver driver) {
			this.driver = driver;

		PageFactory.initElements(driver, this);

		
		}

		
		
	//locating elements set variables
		
		
		
		//Organization Main module functionality code
		
		@FindBy(xpath = "//a[@title='Organization']")
			
		private WebElement organization;
		
		 //Getter method return the element value
		
		public WebElement organization() {
			
			
			return organization;
		}
		

		
		//Organization functionality code
		
		
		@FindBy(xpath = "//a[@title='Organization']")
		
		
		private WebElement ORG1;
		
		
		
		
 //Getter method return the element value
		
		public WebElement ORG1() {
			
			
			return ORG1;
		}
		
		 //Users module functionality code
		
		@FindBy(xpath = "//span[text()='Users']")
		
		
		private WebElement users;
		
		
		
////		//Getter method return the element value
		
				public WebElement users() {
					
					
					return users;
				}		
//		
//			@FindBy(xpath = "//button[@class='btn btn-primary btn-theme']")	
//			
//			private WebElement addbtn;
//			
//			
//			
//			//Getter method return the element value
//			
//			public WebElement addbtn() {
//				
//				
//				return addbtn;
//			}
//			
//				
//			
//			
//			
//			@FindBy(id = "firstName")
//			
//			
//			private WebElement firstname;
//			
//			
//			
//			
//
//			//Getter method return the element value
//			
//			public WebElement firstname() {
//				
//				
//				return firstname;
//			}
//			
//				
//			
//			@FindBy(id = "lastName")
//			
//			
//			private WebElement lastname;
//			
//			
//           //Getter method return the element value
//			
//			public WebElement lastname() {
//				
//				
//				return lastname;
//			}
//			
//			
//			
//			@FindBy(id = "email")
//			
//			
//			private WebElement Email;
//			
//			
//			
// //Getter method return the element value
//			
//			public WebElement Email() {
//				
//				
//				return Email;
//			}
//			
//			
//			@FindBy(xpath = "(//input[@type='text'])[5]")
//			
//			
//			private WebElement licensetype;
//			
//			
// //Getter method return the element value
//			
//			public WebElement licensetype() {
//				
//				
//				return licensetype;
//			}
//			
//			
//			
//			@FindBy(xpath = "(//span[@class='ng-option-label ng-star-inserted'])[1]")
//			
//			
//			private WebElement active;
//			
//			
////Getter method return the element value
//			
//			public WebElement active() {
//				
//				
//				return active;
//			}
//			
//			
//			@FindBy(xpath = "(//div[@class='ng-input'])[2]")
//			
//			
//			private WebElement roles;
//			
//			
////Getter method return the element value
//			
//			public WebElement roles() {
//				
//				
//				return roles;
//			}
//			
//			
//			
//			
//			@FindBy(xpath = "(//input[@type='text'])[7]")
//			
//			
//			private WebElement selectdesignation;
//			
//			
//			
////Getter method return the element value
//			
//			public WebElement selectdesignation() {
//				
//				
//				return selectdesignation;
//			}
//			
//			
//			
//			@FindBy(xpath = "(//div[@class='ng-placeholder'])[4]")
//			
//			
//			private WebElement status;
//			
//			
//			
////Getter method return the element value
//			
//			public WebElement status() {
//				
//				
//				return status;
//			}
//			
//			
//			
//			@FindBy(xpath = "(//div[@class='ng-input'])[5]")
//			
//			
//			private WebElement division;
//			
//			
////Getter method return the element value
//			
//			public WebElement division() {
//				
//				
//				return division;
//			}
//			
//			
//			
//			@FindBy(xpath = "(//div[@class='ng-input'])[6]")
//			
//			
//			private WebElement department;
//			
//			
////Getter method return the element value
//			
//			public WebElement department() {
//				
//				
//				return department;
//			}
//			
//			
//			
//			
//			
//			@FindBy(xpath = "(//div[@class='ng-input'])[7]")
//			
//			private WebElement unit;
//			
//			
//			
////Getter method return the element value
//			
//			public WebElement getunit() {
//				
//				return unit;
//				
//				
//			}
//				
//				@FindBy(xpath = "(//button[@type='submit'])[2]")
//				
//				
//				private WebElement savebtn;
//				
//				
//				//Getter method return the element value
//				
//				public WebElement savebtn() {
//					
//					
//					return savebtn;
//				
//			}
//				// Performaning actions page class itself
//				
//				
			public void create() throws InterruptedException {
					
					wait.until(ExpectedConditions.visibilityOf(organization));
					
					click(organization);
				
					
					wait.until(ExpectedConditions.visibilityOf(ORG1));
					
					
					click(ORG1);
					
					
					
					wait.until(ExpectedConditions.visibilityOf(users));
					
					
					click(users);
					
//                     wait.until(ExpectedConditions.visibilityOf(addbtn));
//					
//					
//					click(addbtn);
//					
//					
//					sendykeys(firstname,"selva");
//					
//					Thread.sleep(2000);
//					
//					sendykeys(lastname,"s");
//					
//					Thread.sleep(2000);
//					
//					
//					sendykeys(Email,"Selvakumar@jethur.com");
//					
//					
//				    // Cast driver to JavascriptExecutor
//			        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//			        // Scroll down by 1000 pixels
//			        js.executeScript("window.scrollBy(0, 5000)");
//			        
//			        Thread.sleep(2000);
//			        
//			        click(licensetype);
//			        
//			        Thread.sleep(20000);
//			        
//			        click(active);
//				}
}
}
