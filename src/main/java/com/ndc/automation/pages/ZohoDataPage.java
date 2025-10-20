package com.ndc.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ZohoDataPage {
    private WebDriver driver;

    public ZohoDataPage(WebDriver driver) {
        this.driver = driver;
    }

    public String extractData(String emailToSearch) throws InterruptedException {
        driver.get("https://crm.zoho.com/crm/org745682607/tab/Home/begin");
      
        // 👉 ADD YOUR XPATHS BELOW
        // Example:
        Thread.sleep(10000);
        driver.findElement(By.xpath("//*[@id=\"topbandSearchIcon\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"primarySearchInput\"]/div/input")).click();
        driver.findElement(By.xpath("//*[@id=\"primarySearchInput\"]/div/input")).sendKeys(emailToSearch);
        Thread.sleep(3000);

        String extractedText = driver.findElement(By.xpath("XPATH_FOR_TEXT_FIELD")).getText();

        // If you need to download a PDF or image, you can add logic here

        return extractedText;
    }
}
