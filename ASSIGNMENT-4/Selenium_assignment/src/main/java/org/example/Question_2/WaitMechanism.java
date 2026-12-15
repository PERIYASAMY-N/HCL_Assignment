package org.example.Question_2;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitMechanism
{
    public static void main(String[] args) throws InterruptedException
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls?utm_source=chatgpt.com");


        WebElement text=driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));
        if(text.isEnabled())
        {
            System.out.println("you are ready to write txt");
        }
        else
        {
            System.out.println("you are not ready to text");
        }
        WebElement enable=driver.findElement(By.xpath("//*[@id=\"input-example\"]/button"));
        enable.click();

//        WebElements text=driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));
//        text.sendkeys("navin");  it showa error

        //************** implicit wait
//          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//          text.sendKeys("navi");


        //*********explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(text));
        text.sendKeys("navin");


        enable.click();

        Thread.sleep(5000);
        enable.click();
        //*******fluent wait

        Wait<WebDriver> wait1=new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);


        WebElement inp=wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"input-example\"]/button")));
        inp.sendKeys("Kavi");

    }
}