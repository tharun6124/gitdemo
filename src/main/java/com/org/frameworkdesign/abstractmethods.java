package com.org.frameworkdesign;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class abstractmethods {
WebDriver driver;
	public abstractmethods(WebDriver driver) {
		
		this.driver=driver;
	}
	
public void explictwait(By findby) {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(25));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	
}
public void invisibilty(By findby) {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(25));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));	
}
public void clickble(By findby) {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(25));
	wait.until(ExpectedConditions.elementToBeClickable(findby));
}
}
