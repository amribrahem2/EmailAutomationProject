package com.ndc.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List; // <-- Import java.util.List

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
        Thread.sleep(3000); // Wait for the next page to load (session error or home)

        // --- NEW CODE TO HANDLE CONCURRENT SESSIONS ---
        try {
            // Use findElements to check for the button without throwing an error
            // This XPath looks for a button containing the text "Terminate All Sessions"
            List<WebElement> terminateButtons = driver.findElements(By.xpath("//button[contains(text(), 'Terminate All Sessions')]"));

            if (!terminateButtons.isEmpty()) {
                // If the list is not empty, the button exists.
                System.out.println("Maximum concurrent sessions screen detected. Clicking 'Terminate All Sessions'...");
                terminateButtons.get(0).click(); // Click the button
                Thread.sleep(3000); // Wait for sessions to terminate and redirect
            } else {
                // Button not found, do nothing and continue
                System.out.println("Proceeding with login...");
            }
        } catch (Exception e) {
            System.out.println("Error while checking for 'Terminate All Sessions' button: " + e.getMessage());
        }
        Thread.sleep(5000);
        // --- END OF NEW CODE ---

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