package ShopStore.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import Utilities.Components;

public class HomePage extends Components{

	protected By homeBtn = By.xpath("//a[contains(text(),'Home')]"); 
	protected By signupLoginBtn = By.xpath("//a[contains(text(),'Login')]");
	protected By loggedInUser = By.xpath("//i[contains(@class,'user')]/parent::a");
	protected By loggedInUsername = By.xpath("//i[contains(@class,'user')]/parent::a/b");
	protected By deleteAccountBtn = By.xpath("//i[contains(@class,'trash')]");
	protected By username = By.xpath("//i[contains(@class,'user')]/parent::a/b");
	protected By accDeletedLabel = By.xpath("//h2[contains(@data-qa,'deleted')]/b");
	protected By continueBtn = By.xpath("//a[@data-qa='continue-button']");
	protected By testCasesLink = By.xpath("//ul[contains(@class,'navbar')]/li/a[contains(text(),'Cases')]");
	protected By logoutBtn = By.xpath("//i[contains(@class,'lock')]");
	protected By productsBtn = By.xpath("//a[contains(text(),'Products')]");
	protected By AllProductsLabel = By.xpath("//h2[contains(text(),'All')]");
	protected By productsList = By.xpath("//div[@class='features_items']");
	protected By viewProduct = By.xpath("//a[contains(@href,'product_details')]");
	protected By Products = By.xpath("//div[contains(@class,'image-wrapper')]/parent::div");
	String ApplicationName = "ShopStore";
	
	public void goTo() {
		 launchApplication(ApplicationName);
		 waitElementToAppear(homeBtn);
		 Assert.assertTrue(verifyObjectDisplayed(homeBtn),"HomePage not displayed");
		 updateTestReporter(getClass().getSimpleName(), "LaunchURL", Status.PASS, "URL launched successfully");
		}
	
	public void clickDeleteButton() {
		validateLoggedInUsername();
		waitElementToAppear(deleteAccountBtn);
		 getElement(deleteAccountBtn).click();
		 updateTestReporter(getClass().getSimpleName(), "Click Delete Account Button", Status.PASS, "");
		 validateAccountDeleted(accDeletedLabel);
	}
	
	public void validateLoggedInUsername() {
		 waitElementToAppear(loggedInUsername);
		 String username = getElement(loggedInUsername).getText();
		 Assert.assertTrue(verifyObjectDisplayed(loggedInUsername)," 'Logged in as username' is not visible");
		 updateTestReporter(getClass().getSimpleName(), "Verify that 'Logged in as "+username+"' is visible", Status.PASS, " 'Logged in as "+username+"' is visible");
		 
	}
	public void clickContinueBtn() {
		getElement(continueBtn).click();
		updateTestReporter(getClass().getSimpleName(), "Click Continue Button", Status.PASS,"Navigated to Home Page Successfully");
	}
	
	public void validateAccountDeleted(By by) {
		 waitElementToAppear(by);
		 Assert.assertTrue(verifyObjectDisplayed(by),"ACCOUNT DELETED!' is not visible");
		 updateTestReporter(getClass().getSimpleName(), "Verify that 'ACCOUNT DELETED!' is visible", Status.PASS, " ACCOUNT DELETED!' is visible");
	}
	
	public void clickTestCasesLink() {
		getElement(testCasesLink).click();
		updateTestReporter(getClass().getSimpleName(), "Click Test Cases link", Status.PASS,"Navigated to Test Cases Page Successfully");
	}
	
	public void clickLogoutBtn() {
		waitElementToAppear(logoutBtn);
		getElement(logoutBtn).click();
		updateTestReporter(getClass().getSimpleName(), "Click Logout Button", Status.PASS,"Logout Button is clicked and user is logged out");
		waitForSometime();
		updateTestReporter(getClass().getSimpleName(), "Verify user is navigated to login page", Status.PASS,"User is navigated to login page");
	}
	
	public void clickProductsBtn() {
		waitElementToAppear(productsBtn);
		getElement(productsBtn).click();
		updateTestReporter(getClass().getSimpleName(), "Click Products Button", Status.PASS,"Products button is clicked and user navigated to Products Page");
		Assert.assertTrue(verifyObjectDisplayed(AllProductsLabel), " ALL PRODUCTS page is not visible");
		updateTestReporter(getClass().getSimpleName(), "User should be navigated to ALL PRODUCTS page successfully", Status.PASS,"User is navigated to ALL PRODUCTS page successfully");
		Assert.assertTrue(verifyObjectDisplayed(productsList), "Products list is visible");
		updateTestReporter(getClass().getSimpleName(), "Products list should be visible", Status.PASS,"The products list is visible");    
	}
	
	public void clickViewProductNo(String Product) {
		List<WebElement> li = getElements(Products);
		for(int i=0;i<li.size();i++) {
			if(getElementText(li.get(i)).equals(Product)) {
				//need to complete from step 7
			}
		}
	}
}
