package org.tests;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Relative extends BaseClass{
	@BeforeClass
	public void setup() {
		launchBrowser("https://automationpractice.pl/");
		
	}
	@Test
    public void byAttribute() {
        driver.findElement(By.xpath("//input[@id='search_query_top']")).sendKeys("Dress");
        driver.findElement(By.xpath("//button[@name='submit_search']")).click();
    }

    @AfterClass
    public void tearDown() {
        quitBrowser();
    }
}

