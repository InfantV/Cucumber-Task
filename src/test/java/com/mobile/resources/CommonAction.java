package com.mobile.resources;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CommonAction {
	
	public static WebDriver driver;
	
	public void insertData(WebElement ele, String prod) {
		
		ele.sendKeys(prod,Keys.ENTER);

	}
	public void WindowHandling() {
		
	        String mainWindow = driver.getWindowHandle();
	        Set<String> allWindows = driver.getWindowHandles();
	        for (String window : allWindows) {
	            if (!window.equals(mainWindow)) {
	                driver.switchTo().window(window);
	                System.out.println("Switched to new window: " + driver.getTitle());
	                driver.close(); 
	            }
	        }

	    }
	

	}


