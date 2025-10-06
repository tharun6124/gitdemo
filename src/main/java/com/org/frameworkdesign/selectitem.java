package com.org.frameworkdesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class selectitem extends abstractmethods {
	WebDriver driver;
	public selectitem(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='card-body']/h5")
	List<WebElement> list;
	By productsby=By.xpath("//div[@class='card-body']/h5");
	By cartid=By.xpath("//button[contains(.,' Cart ')]");
	@FindBy(xpath="//button[contains(.,' Cart ')]")
	WebElement cart;
	By pineer=By.cssSelector(".ng-animating");
	@FindBy(xpath="//button[.='Checkout']")
	WebElement check;
	By che=By.xpath("//button[.='Checkout']");
	
	public List<WebElement> elementsget() {
		explictwait(productsby);
		return list;
	}
	
	public void clickitem() {
		int index=0;
		for(WebElement items:list) {
			String item=items.getText();
			
			if(item.contains("ZARA COAT 3")) {
				driver.findElements(By.xpath("//button[@class='btn w-10 rounded']")).get(index).click();
				 
			}
			index++;
			
		}
	}
	
	public void clickcart() {
		invisibilty(pineer);
       clickble(cartid);
		cart.click();
	}
	
	public void dcheckout() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", check);
		invisibilty(pineer);
		clickble(che);
		check.click();
	}

}
