package pageobjectoriented;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.org.frameworkdesign.basetest;
import com.org.frameworkdesign.carddeatils;
import com.org.frameworkdesign.login;
import com.org.frameworkdesign.selectitem;

public class POM extends basetest {
	
	WebDriver driver;
		
	
@Test
	public void pommain() throws Exception {
	
	  open();
	  driver=getdriver();
//
//		 driver=new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
//		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		login log=new login(driver);
		log.enter("ganeshburada2001@gmail.com", "Ganesh@2001");
		selectitem select=new selectitem(driver);
		List<WebElement> list= select.elementsget();
		//List<WebElement> list=new ArrayList<WebElement>(driver.findElements(By.xpath("//div[@class='card-body']/h5")));
		select.clickitem();
		select.clickcart();
		select.dcheckout();
		carddeatils carddt=new carddeatils(driver);
		List<WebElement>select1= carddt.options();
		carddt.card();
		
	}

}
