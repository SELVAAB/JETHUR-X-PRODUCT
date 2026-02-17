package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Deletepage extends Generic {

	// Declaring global level access

	public WebDriver driver;

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	// Constructor

	public Deletepage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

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

	// Delete button functionality code

	@FindBy(xpath = "(//a[@class='dropdown-item cursor-pointer'])[5]")

	private WebElement deletebtn;

	// getter methods return value

	public WebElement deletebtn() {

		return deletebtn;
	}

	// Delete item user functionality code

	@FindBy(xpath = "//button[@class='swal2-cancel btn btn-secondary btn-theme-outline me-2']")

	private WebElement deletecancelbutton;

// getter methods return value

	public WebElement deletecancelbutton() {

		return deletecancelbutton;
	}

	public void deletefunction() throws InterruptedException {

		wait.until(ExpectedConditions.visibilityOf(elipses));

		click(elipses);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(deletebtn));

		click(deletebtn);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(deletecancelbutton));

		click(deletecancelbutton);

	}

}
