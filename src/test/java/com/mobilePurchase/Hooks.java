package com.mobilePurchase;

import com.mobile.resources.CommonAction;
import java.time.Duration;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import com.mobile.resources.CommonAction;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends CommonAction {
	CommonAction c = new CommonAction();
	
	@Before
	public void beforeMethod() {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\HP\\eclipse1-workspace\\AprilBatch\\CucumberTask\\Driver\\msedgedriver.exe");
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("start-maximized");
			eo.addArguments("disable-popup-blocking");
			eo.addArguments("--headless");
			driver=new EdgeDriver(eo);
//			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
   }
	@After
	public void afterMethod() {
		System.out.println("after");
		driver.quit();

	}

}
