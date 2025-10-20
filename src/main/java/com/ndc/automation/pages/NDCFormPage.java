package com.ndc.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NDCFormPage {
    private WebDriver driver;

    public NDCFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillForm(String extractedData) {
        // 👉 ADD YOUR XPATHS BELOW to map Zoho extracted data to NDC form fields
        driver.findElement(By.xpath("XPATH_FOR_FIELD1")).sendKeys(extractedData);

        // Example of submitting:
        // driver.findElement(By.xpath("XPATH_FOR_SUBMIT_BUTTON")).click();
    }
}
