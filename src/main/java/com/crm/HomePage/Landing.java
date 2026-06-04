package com.crm.HomePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landing {
	@FindBy(partialLinkText = "Login")
	private WebElement login_page;
	
	public WebElement getlogin() {
		return login_page;
	}
	public Landing(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(partialLinkText = "Features")
	private WebElement features;
	
	@FindBy(partialLinkText = "Demo")
	private WebElement demo;
	
	@FindBy(partialLinkText = "Marketplace")
	private WebElement marketPlace;
	
	@FindBy(partialLinkText = "Blog")
	private WebElement blog;
	
	@FindBy(partialLinkText = "Download")
	private WebElement downloads;
	
	@FindBy(xpath = "//a[contains(text(),'Resources ')]")
	private WebElement resources;

	@FindBy(xpath = "(//div[@class='navbar-right hidden-xs']/a)[2]")
	private WebElement register;
	
	public WebElement getfeatures() {
		return features;
	}
	public WebElement getdemo() {
		return demo;
	}
	public WebElement getmarketplace() {
		return marketPlace;
	}
	public WebElement getblog() {
		return blog;
	}
	public WebElement getdownloads() {
		return downloads;
	}
	public WebElement getresources() {
		return resources;
	}
	public WebElement getregister() {
		return register;
	}
	@FindBy(css = ".btn.btn-success.btn-xl")
	private WebElement startNow;
	public WebElement getstartNow() {
		return startNow;
		
	}
	@FindBy(css = ".btn.btn-white.btn-xl")
	private WebElement freeDownload;
	public WebElement getfreeDownload() {
		return freeDownload;
	}
	
	@FindBy(partialLinkText = "Quick Guide")
	private WebElement quickGuide;
	public WebElement getQuickGuide() {
		return quickGuide;
	}
	
	@FindBy(partialLinkText = "View Demo")
    private WebElement viewDemo;
	public WebElement getViewDemo() {
		return viewDemo;
	}
    
	
	
}
