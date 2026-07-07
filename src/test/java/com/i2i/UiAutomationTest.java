package com.i2i;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UiAutomationTest {

    @Test
    public void testHerokuappLogin() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        
        //  test sitesine git
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();

        //  sitenin HTML ID'lerine göre elementleri bul
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        
        //  sitenin test giriş bilgileri
        usernameField.sendKeys("tomsmith");
        passwordField.sendKeys("SuperSecretPassword!");

       
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        
        Thread.sleep(3000);

        //  Giriş yapınca ekranda "Secure Area" yazısı
        String expectedUrl = "https://the-internet.herokuapp.com/secure";
        String actualUrl = driver.getCurrentUrl();
        
        Assertions.assertEquals(expectedUrl, actualUrl, "Giriş başarısız oldu!");

        // Tarayıcıyı kapat
        driver.quit();
    }
}