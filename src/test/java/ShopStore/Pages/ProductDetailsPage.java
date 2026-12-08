package ShopStore.Pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import Utilities.Components;

public class ProductDetailsPage extends Components{

	protected By productName = By.xpath("//div[@class='product-information']/h2");
	protected By category = By.xpath("//div[@class='product-information']/p[contains(text(),'Category')]");
	protected By price = By.xpath("//div[@class='product-information']/span/span");
	protected By availability = By.xpath("//div[@class='product-information']/p/b[contains(text(),'Availability')]/parent::p");
	protected By condition = By.xpath("//div[@class='product-information']/p/b[contains(text(),'Condition')]/parent::p");
	protected By brand = By.xpath("//div[@class='product-information']/p/b[contains(text(),'Brand')]/parent::p");
	
	public void validateProductDetails(String PName,String Category, String Price,String Availability, String Condition, String Brand) {
		
		waitElementToAppear(productName);
		Assert.assertTrue(verifyObjectDisplayed(productName), "Product Name not displayed");
		Assert.assertTrue(getTrimText(productName).equals(PName), "Incorrect Product Name");
		Assert.assertTrue(verifyObjectDisplayed(category), "Category not displayed");
		Assert.assertTrue(getTrimText(category).equals(Category), "Incorrect Category");
		Assert.assertTrue(verifyObjectDisplayed(price), "Price not displayed");
		Assert.assertTrue(getTrimText(price).equals(Price), "Incorrect Price");
		Assert.assertTrue(verifyObjectDisplayed(availability), "Availability not displayed");
		Assert.assertTrue(getTrimText(availability).equals(Availability), "Incorrect Availability");
		Assert.assertTrue(verifyObjectDisplayed(condition), "Condition not displayed");
		Assert.assertTrue(getTrimText(condition).equals(Condition), "Incorrect Condition");
		Assert.assertTrue(verifyObjectDisplayed(brand), "Brand not displayed");
		Assert.assertTrue(getTrimText(brand).equals(Brand), "Incorrect Brand");
		System.out.println(getTrimText(productName));
		System.out.println(getTrimText(category));
		System.out.println(getTrimText(price));

		updateTestReporter(getClass().getSimpleName(), "Verify product details are visible: product name, category, price, availability, condition, brand", Status.PASS, " Product details are visible: product name, category, price, availability, condition, brand");

	}
	
	
}
