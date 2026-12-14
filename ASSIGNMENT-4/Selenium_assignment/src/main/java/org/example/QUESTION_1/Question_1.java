package org.example.QUESTION_1;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Question_1 {
    public static void main(String[] args) {
        WebDriver driver =new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        WebElement logo = driver.findElement(By.xpath("//div[@class='login_logo']"));
        if(logo.isDisplayed())
        {
            System.out.println("Logo Text "+logo.getText());
        }
        else
        {
            return;
        }

        WebElement username= driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
        username.sendKeys("standard_user");
        WebElement password= driver.findElement(By.xpath("//*[@id=\"password\"]"));
        password.sendKeys("secret_sauce");
        WebElement login=driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
        login.click();

    }
}