package com.mobile.objectRepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mobile.resources.CommonAction;

public class MobilePurchasePage extends CommonAction {

	public MobilePurchasePage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath= "//div[contains(text(),'iPhone')][1]")
	private WebElement product;
	
	@FindBy(name= "q")
	private WebElement search;

	public WebElement getProduct() {
		return product;
	}

	public WebElement getSearch() {
		return search;
	}
	
	
}
