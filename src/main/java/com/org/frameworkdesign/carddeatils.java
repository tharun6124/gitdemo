package com.org.frameworkdesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class carddeatils extends abstractmethods {
	WebDriver driver;
	
	public carddeatils(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//input[@class='input txt']")
	WebElement cvv;
	By ele=By.xpath("//input[@class='input txt']");
	@FindBy(xpath="//div[text()='Name on Card ']/following-sibling::input")
	WebElement name;
	@FindBy(xpath="//div[@class='form-group']/input")
	WebElement country;
	@FindBy(xpath="//section[@class='ta-results list-group ng-star-inserted']/button//span")
	List<WebElement> select;
	
	public List<WebElement> options(){
		return select;
	}
	
	public void card() {
		explictwait(ele);
		cvv.sendKeys("654");
		name.sendKeys("ganesh");
		country.sendKeys("India");
		for(WebElement names1:select) {
			String name=names1.getText();
			System.out.println(name);
			if(name.equalsIgnoreCase("India")) {
				names1.click();
	}
		}
		}


}
