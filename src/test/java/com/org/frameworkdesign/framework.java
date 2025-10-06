package com.org.frameworkdesign;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.internal.invokers.AbstractParallelWorker.Arguments;

public class framework {

	public static void main(String[] args) throws Exception {
	}
	
	@Test
		public void register() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.className("btn1")).click();
		driver.findElement(By.id("firstName")).sendKeys("Ganesh");
		driver.findElement(By.id("lastName")).sendKeys("Burada");
		driver.findElement(By.id("userEmail")).sendKeys("ganeshburada2001@gmail.com");
		driver.findElement(By.id("userMobile")).sendKeys("1234567890");
		Select select=new Select(driver.findElement(By.xpath("//select[contains(@class,'untouched ')]")));
		select.selectByIndex(1);
		driver.findElement(By.xpath("//input[@value='Male']")).click();
		driver.findElement(By.id("userPassword")).sendKeys("Ganesh@2001");
		driver.findElement(By.id("confirmPassword")).sendKeys("Ganesh@2001");
		driver.findElement(By.xpath("//input[@class='ng-untouched ng-pristine ng-invalid']")).click();
		driver.findElement(By.xpath("//input[@id='login']")).click();
		}
	@Test
	public void login() throws Exception {
		WebDriver driver=new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("userEmail")).sendKeys("ganeshburada2001@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Ganesh@2001");
		driver.findElement(By.id("login")).click();
		
		//select required item
		
		List<WebElement> list=new ArrayList<WebElement>(driver.findElements(By.xpath("//div[@class='card-body']/h5")));
		int index=0;
		for(WebElement items:list) {
			String item=items.getText();
			
			if(item.contains("ZARA COAT 3")) {
				driver.findElements(By.xpath("//button[@class='btn w-10 rounded']")).get(index).click();
				 
			}
			index++;
			
		}
		
	

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,' Cart ')]"))).click();
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	WebElement once=driver.findElement(By.xpath("//button[.='Checkout']"));
	WebElement check= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[.='Checkout']")));
//	js.executeScript("arguments[0].scrollIntoView(flase)",once);
	 
	check.click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='input txt']")));
	driver.findElement(By.xpath("//input[@class='input txt']")).sendKeys("652");
	driver.findElement(By.xpath("//div[text()='Name on Card ']/following-sibling::input")).sendKeys("ganesh");
	driver.findElement(By.xpath("//div[@class='form-group']/input")).sendKeys("India");
	List<WebElement> list1=new ArrayList<WebElement>(driver.findElements(By.xpath("//section[@class='ta-results list-group ng-star-inserted']/button//span")));
	for(WebElement names:list1) {
		String name=names.getText();
		System.out.println(name);
		if(name.equalsIgnoreCase("India")) {
			names.click();
		}
	}
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'btnn ')]")));
	driver.findElement(By.xpath("//a[contains(@class,'btnn ')]")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@class='ng-star-inserted']")));
	 String orderid=driver.findElement(By.xpath("//label[@class='ng-star-inserted']")).getText();
	driver.findElement(By.xpath("//label[contains(.,'History')]")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/tbody/tr/th")));
	String orderis2=driver.findElement(By.xpath("//table/tbody/tr/th")).getText();
	Assert.assertEquals(orderis2,orderid);
	//driver.quit();
	}
	
}


