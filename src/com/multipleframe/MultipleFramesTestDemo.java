package com.multipleframe;

import com.Utilities.Helper;
import library.Reusability;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;


public class MultipleFramesTestDemo {
	public WebDriver driver;
	
	@Test
	public void Frames() throws Exception{
		

		driver = Helper.startBrowser("GC");
		driver.navigate().to("file:///C:/Multiple%20Frames/3frames.html");
		Thread.sleep(5000);
		Reusability.capturedScreenShot(driver, "1. Launch Application");
		int totalnoofframes = driver.findElements(By.tagName("iframe")).size();
		System.out.println("number of frames: " + totalnoofframes);
		
		
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("(//input[@name='log_submit'])[1]")).click();
		Reusability.capturedScreenShot(driver,  "2.Launch Application");
		
		driver.navigate().to("file:///C:/Multiple%20Frames/3frames.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/a")).click();
		
		driver.navigate().to("https://www.selenium.dev");
		driver.findElement(By.xpath("/html/body/a")).click();
		Thread.sleep(5000);
		driver.navigate().to("file:///C:/Multiple%20Frames/3frames.html");
		
		driver.switchTo().frame("Swag Labs");
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button')")).click();
		Reusability.capturedScreenShot(driver,  "2.Close Application");
		driver.quit();
		
	}
}
