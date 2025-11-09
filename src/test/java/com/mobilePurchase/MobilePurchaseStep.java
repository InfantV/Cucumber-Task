package com.mobilePurchase;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import com.mobile.objectRepository.MobilePurchasePage;
import com.mobile.resources.CommonAction;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MobilePurchaseStep extends CommonAction {
	
	CommonAction c = new CommonAction();
	MobilePurchasePage m = new MobilePurchasePage();
	@Given("User launch the browser")
	public void user_launch_the_browser() {
		System.out.println("launch");
	}
	

	@And("Login into Flipkart page")
	public void login_into_flipkart_page() {
		driver.get("https://www.flipkart.com/");
		
	}

	@When("User search the mobile")
	public void user_search_the_mobile() {
	
		c.insertData(m.getSearch(), "iphone");
		
		 m.getProduct().click();
	}

	@And("User Select the mobile")
	public void user_select_the_mobile() {
		System.out.println("user selected the product");
	}

	@Then("User handling the windows")
	public void user_handling_the_windows() {
		System.out.println("windows handling");
		c.WindowHandling();

	}
	@When("User search the mobile by using List")
	public void user_search_the_mobile_by_using_list(DataTable dataTable) {
		
		List<String> asList = dataTable.asList();
		for(int i=0;i<asList.size();i++) {
			WebElement searchBox = driver.findElement(By.name("q"));
			searchBox.sendKeys(asList.get(i),Keys.ENTER);
			 WebElement prod1 = driver.findElement(By.xpath("//div[contains(text(),'"+asList.get(i)+"')][1]"));
			 prod1.click();			
		}
	
		}
}
//	@When("User search the mobile by using Map")
//	public void user_search_the_mobile_by_using_Map(DataTable dataTable) {
//		Map<String, String> asMap = dataTable.asMap(String.class,String.class);
//		 for (Entry<String,String>x:asMap.entrySet()) {
//			 WebElement searchBox = driver.findElement(By.name("q"));
//			 searchBox.sendKeys(asMap.get(x.getKey()),Keys.ENTER);
//			 WebElement prod1 = driver.findElement(By.xpath("//div[contains(text(),'"+asMap.get(x.getKey())+"')][1]"));
//			 prod1.click();		
//		 }
//	}
//	@When("User search the mobile {string}")
//	public void user_search_the_mobile(String names) {
//		 WebElement searchBox = driver.findElement(By.name("q"));
//		 searchBox.sendKeys((names),Keys.ENTER);
//		 WebElement prod1 = driver.findElement(By.xpath("//div[contains(text(),'"+names+"')][1]"));
//		 prod1.click();	
//	}
//}
