package com.demo2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MavendemoTest {
	
	WebDriver driver = new EdgeDriver();
	@BeforeTest
	public void LanuchEdgeBrowser() {
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();	
	}
	@Test
	public void GetTitle() {
		driver.getTitle();
		System.out.println(driver.getTitle());
	}
	@AfterTest
	public void Close() {
		driver.close();
	}

}
