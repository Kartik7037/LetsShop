package ShopStore.Pages;

import org.openqa.selenium.By;

import com.aventstack.extentreports.Status;

import Utilities.Components;

public class ProductsPage extends Components{

	protected By viewProduct = By.xpath("//a[contains(@href,'product_details')]"); 
	
	
	
	public void clickViewProductBtn() {
		waitElementToAppear(viewProduct);
		getElement(viewProduct).click();
		updateTestReporter(getClass().getSimpleName(), "Click View Product Button", Status.PASS,"Navigated to Product Details Page Successfully");
		

	}
}
