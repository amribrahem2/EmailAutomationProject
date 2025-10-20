package com.ndc.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NDCLoginPage {
    private WebDriver driver;

    public NDCLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) {
        driver.get("https://admin-v2.ndceg.com/auth/login");

        // 👉 ADD YOUR XPATHS BELOW
        driver.findElement(By.xpath("XPATH_FOR_EMAIL_INPUT")).sendKeys(email);
        driver.findElement(By.xpath("XPATH_FOR_PASSWORD_INPUT")).sendKeys(password);
        driver.findElement(By.xpath("XPATH_FOR_LOGIN_BUTTON")).click();

        try {
            // Wait for manual OTP entry (20 seconds)
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
