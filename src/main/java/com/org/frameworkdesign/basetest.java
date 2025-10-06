package com.org.frameworkdesign;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class basetest {
	WebDriver driver;
	

	public void open() throws Exception {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Tharun\\frameworkdesign\\src\\test\\java\\pageobjectoriented\\globaldata.properties");
		prop.load(fis);
		String browser1=System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		switch (browser1.toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");
			break;
		case "firefox":
			driver=new FirefoxDriver();
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");
			break;
		case "edge":
			driver=new EdgeDriver();
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");
			break;

		default:
			System.out.println("the browsername is wrong");
			break;
		}
		
		
	}
	
	public WebDriver getdriver() {
		return driver;
	}

}
