package com.ndc.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ZohoLoginPage {
    private WebDriver driver;

    public ZohoLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) throws InterruptedException {
        driver.get("https://crm.zoho.com/crm/org745682607/tab/Home/begin");
        Thread.sleep(3000);
        // 👉 ADD YOUR XPATHS BELOW
        driver.findElement(By.xpath("//input[contains(@placeholder, 'Email')]")).sendKeys(email);
        WebElement nextbutton = driver.findElement(By.xpath("//*[@id=\"nextbtn\"]"));
        nextbutton.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[contains(@placeholder, 'password')]")).sendKeys(password);
        driver.findElement(By.xpath("//*[@id=\"nextbtn\"]")).click();
        Thread.sleep(2000);
        /*
        driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[5]/a[2]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div[8]/div[6]/div")).click();
      
        driver.findElement(By.xpath("//*[@id=\"input-«r6»\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"input-«r6»\"]")).sendKeys("CRM");
        
      
        driver.findElement(By.xpath("//*[@id=\"«r0»\"]/div/div[3]/div/div[2]/div[1]/a")).click();
        */
    }
}
