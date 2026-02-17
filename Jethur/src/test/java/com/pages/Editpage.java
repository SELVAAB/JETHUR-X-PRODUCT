package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Editpage extends Generic {

	// Declaring global level access

	public WebDriver driver;

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	// Constructor

	public Editpage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	// Users functionality code

	@FindBy(xpath = "//span[text()='naseeha.sahla@gmail.com']")

	private WebElement Users;

	// Getter method return the value

	public WebElement getUsers() {

		return Users;
	}

	// Task tab view functionality

	@FindBy(xpath = "//a[text()=' Tasks ']")

	private WebElement task;

//Getter method return the value 

	public WebElement task() {

		return task;
	}

	// Action btn functionality code

	@FindBy(id = "dropdownMenuButton1")

	private WebElement Actionsbtn;

//Getter method return the value 

	public WebElement Actionsbtn() {

		return Actionsbtn;
	}

	// Delegation taskbtn functionality code

	@FindBy(xpath = "(//a[@class='dropdown-item cursor-pointer'])[1]")

	private WebElement delegationtaskbtn;

//Getter method return the value 

	public WebElement delegationtaskbtn() {

		return delegationtaskbtn;
	}

	// Delegation closebtn functionality code

	@FindBy(xpath = "(//button[@class='btn-close'])[1]")

	private WebElement Delegationclosebtn;

//Getter method return the value 

	public WebElement Delegationclosebtn() {

		return Delegationclosebtn;
	}

	// Actions btn functionality code

	@FindBy(id = "dropdownMenuButton1")

	private WebElement Actionsbtn1;

//Getter method return the value 

	public WebElement Actionsbtn1() {

		return Actionsbtn1;
	}

	// Delegation history functionality code

	@FindBy(xpath = "(//a[@class='dropdown-item cursor-pointer'])[2]")

	private WebElement Delegationhistory;

//Getter method return the value 

	public WebElement Delegationhistory() {

		return Delegationhistory;
	}

	// Delegationdetails functionality code

	@FindBy(xpath = "(//button[@class='btn-close'])[2]")

	private WebElement Delegationdetails;

//Getter method return the value 

	public WebElement Delegationdetails() {

		return Delegationdetails;
	}

	// User documents functionality

	@FindBy(xpath = "//a[text()=' User Documents ']")

	private WebElement Userdocumentstab;

//Getter method return the value 

	public WebElement Userdocumentstab() {

		return Userdocumentstab;
	}

	// Job description tab

	@FindBy(xpath = "//a[text()=' Job Description ']")

	private WebElement JD;

//Getter method return the value 

	public WebElement JD() {

		return JD;
	}

	// Notification functionality

	@FindBy(xpath = "//a[@class='sm-back-btn']")

	private WebElement backbtn;

	// getter methods return value

	public WebElement backbtn() {

		return backbtn;
	}

	// elipse functionality code

	@FindBy(id = "action4")

	private WebElement elipses;
	

	public WebElement getelipses() {

		return elipses;
	}

	// edit btn functionality code

	@FindBy(xpath = "(//a[@class='dropdown-item cursor-pointer'])[4]")

	private WebElement editbutton;

	// getter methods return value

	public WebElement editbutton() {

		return editbutton;
	}

	// mobilenumber functionality code

	@FindBy(id = "mobile")

	private WebElement mobilenumbertextbox;

	// getter methods return value

	public WebElement mobilenumbertextbox() {

		return mobilenumbertextbox;
	}

	// cancel button functionality code

	@FindBy(xpath = "//button[@class='btn btn-secondary btn-theme-outline me-2']")

	private WebElement cancelbutton;

	// getter methods return value

	public WebElement cancelbutton() {

		return cancelbutton;
	}

	public void edituser() throws InterruptedException {

		wait.until(ExpectedConditions.visibilityOf(Users));

		click(Users);

		wait.until(ExpectedConditions.visibilityOf(task));

		click(task);

		wait.until(ExpectedConditions.visibilityOf(Actionsbtn));

		click(Actionsbtn);

		wait.until(ExpectedConditions.visibilityOf(delegationtaskbtn));

		click(delegationtaskbtn);

		wait.until(ExpectedConditions.visibilityOf(Delegationclosebtn));

		click(Delegationclosebtn);

		wait.until(ExpectedConditions.visibilityOf(Actionsbtn1));

		click(Actionsbtn1);

		wait.until(ExpectedConditions.visibilityOf(Delegationhistory));

		click(Delegationhistory);

		wait.until(ExpectedConditions.visibilityOf(Delegationdetails));

		click(Delegationdetails);

		wait.until(ExpectedConditions.visibilityOf(Userdocumentstab));

		click(Userdocumentstab);

		wait.until(ExpectedConditions.visibilityOf(JD));

		click(JD);

		wait.until(ExpectedConditions.visibilityOf(backbtn));

		click(backbtn);

		wait.until(ExpectedConditions.visibilityOf(elipses));

		click(elipses);

		wait.until(ExpectedConditions.visibilityOf(editbutton));

		click(editbutton);

		Thread.sleep(3000);

		sendykeys(mobilenumbertextbox, "01234567");

		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(cancelbutton));

		click(cancelbutton);
	}
}
