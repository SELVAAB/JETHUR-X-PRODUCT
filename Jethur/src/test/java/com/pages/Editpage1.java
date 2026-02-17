package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Editpage1  extends Generic{
	
	
	
	// Declaring global level access
	
				public WebDriver driver;
				
				WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));

				
				
				
				//Constructor
				
				
				public Editpage1(WebDriver driver) {
					this.driver = driver;

				PageFactory.initElements(driver, this);

				
				}
				
				
				@FindBy(id = "action4")
				
				private WebElement elipses;
				
				
				public WebElement getelipses() {
					
					
					return elipses;
				}
				
				
				public void edit() {
					
					driver.navigate().back();
					//wait.until(ExpectedConditions.visibilityOf(elipses));
					
					
					click(elipses);
				}

}
