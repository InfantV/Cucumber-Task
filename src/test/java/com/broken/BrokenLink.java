package com.broken;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class BrokenLink {
	static WebDriver driver;
	public static void main(String[] args) throws  IOException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\HP\\eclipse1-workspace\\AprilBatch\\CucumberTask\\Driver\\msedgedriver.exe");	
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		
		List<WebElement> links = driver.findElements(By.tagName("link"));
		Iterator<WebElement> it = links.iterator();
		while(it.hasNext()) {
			WebElement next = it.next();
			String href = next.getAttribute("href");
//			System.out.println(href);
			if (href.isEmpty() || href==null) {
				System.out.println("Give link is empty or Null"+ href);
			}
//			else if(!href.startsWith("https://www.flipkart.com/")) {
//				System.out.println("Given link in not a ownlink");
//			}
			else {
				try {
					HttpURLConnection http = (HttpURLConnection)(new URL(href).openConnection());
					http.setRequestMethod("HEAD");
					http.connect();
					int rc = http.getResponseCode();
					if(rc==200) {
						System.out.println("Given link in not a broken link"+ href);
					}else {
						System.out.println("Given link is a broken link"+ href);
					}
					
				} catch (MalformedURLException e) {
					// TODO: handle exception
				}
				
			}
		}
}
	}


