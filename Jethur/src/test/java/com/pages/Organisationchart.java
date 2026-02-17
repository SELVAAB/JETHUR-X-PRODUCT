package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generics.Generic;

public class Organisationchart extends Generic {

	// Declaring global level access

	public WebDriver driver;

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	// Constructor

	public Organisationchart(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@class='navbar-toggle sidebar-toggle']")

	private WebElement hamburgermenu;
	
	

	@FindBy(xpath = "//span[text()='Organization Chart']")

	private WebElement organisationchartmenu;

	public WebElement getorganisation() {

		return organisationchartmenu;

	}

	
	
	

	public WebElement getorganisationunit() {

		return organisationchartmenu;

	}
	
	@FindBy(xpath = "//span[text()='Organization Unit']")

	private WebElement organisationunit;
	
	
	
	public WebElement organisationunit() {

		return organisationunit;

	}
	

	
	@FindBy(xpath = "//span[text()='Policies']")
	
	private WebElement policesmenu;
	
	
	
	public WebElement getpolicesmenu() {

		return policesmenu;

	}
	
	
	@FindBy(xpath = "//span[text()='122dOCUMENT1.docx']")
	
	private WebElement policylistonedocument;
	
	
	public WebElement getpolicylistonedocument() {

		return policesmenu;

	}
	
	
	@FindBy(xpath = "//a[@class='sm-back-btn']")
	
	private WebElement backbtn;
	
	
	public WebElement getbackbtn() {
		
		
		return backbtn;
	}
	
	
	
	@FindBy(xpath = "//span[text()='Process']")
	
	private WebElement processmenu;
	
	
	public WebElement getprocessmenu() {
		
		
		return processmenu;
	}
	
	
	
	@FindBy(xpath = "//span[text()='Document Control Process']")
	
	private WebElement documentconrolprocess;
	
	
	public WebElement getdocumentconrolprocess() {
		
		return documentconrolprocess;
	}
	
	
	@FindBy(xpath = "//a[text()=' Back ']")
	
	private WebElement backbutton;
	
	
	public WebElement getbackbutton() {
		
		
		return backbutton;
	}
	
	
	
	
	@FindBy(xpath = "(//span[text()='Report'])[1]")
	
	private WebElement report;
	
	
	public WebElement getreport() {
		
		
		return report;
	}
	
	
	
	@FindBy(xpath = "(//span[@class='document-label'])[1]")
	
	
	private WebElement PDF;
	
	
	public WebElement getPDF() {
		
		
		return PDF;
	}
	
	
	@FindBy(xpath = "(//h5[@class='mt-0 mb-1 fw-500'])[1]")
	
	private WebElement MOMtesting;
	
	
	public WebElement getMOMtesting() {
		
		
		return MOMtesting;
	}
	
	
	@FindBy(xpath = "//button[text()='Download ']")
	
	private WebElement downloadBTN;
	
	
	public WebElement getdownloadBTN() {
		
		
		return downloadBTN;
	}
	
	
	
	
	
	// Click hamburger menu
	public void HamburgerMenu() throws InterruptedException {
		hamburgermenu.click();

		Thread.sleep(3000);

		organisationchartmenu.click();

		Thread.sleep(3000);
		hamburgermenu.click();

		Thread.sleep(3000);
		organisationunit.click();

		
		Thread.sleep(3000);
		
		hamburgermenu.click();
		
		
		Thread.sleep(3000);

		
		policesmenu.click();
		
		Thread.sleep(3000);
		policylistonedocument.click();
		
		Thread.sleep(3000);
		
		backbtn.click();
		
		Thread.sleep(3000);
		
		hamburgermenu.click();
		
		Thread.sleep(3000);
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", processmenu);
		//JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("arguments[0].scrollIntoView(true);", processmenu);

       // Thread.sleep(500);

       // processmenu.click();
		//processmenu.click();
		
		Thread.sleep(3000);
		documentconrolprocess.click();
		
		Thread.sleep(3000);
		
         backbutton.click();
         
         Thread.sleep(3000);
         hamburgermenu.click();
         
         Thread.sleep(4000);
         
       //  PDF.click();

         
         JavascriptExecutor js1 = (JavascriptExecutor) driver;
 		js1.executeScript("arguments[0].click();", report);
         
 		Thread.sleep(3000);
 		 PDF.click();
 		 
 		 
 		 Thread.sleep(3000);
 		 
 		 MOMtesting.click();
 		 
 		 Thread.sleep(3000);
 		 
 		 downloadBTN.click();
 		 
 		 
 		 
	}

}
