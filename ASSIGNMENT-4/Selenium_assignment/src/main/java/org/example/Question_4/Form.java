package org.example.Question_4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Scanner;
import java.time.Duration;

public class Form
{
    public static void main(String[] args) throws InterruptedException
    {
        Scanner ob=new Scanner(System.in);

        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://demoqa.com/automation-practice-form");
        WebElement fname=driver.findElement(By.xpath("//*[@id=\"firstName\"]"));
        fname.sendKeys("Navin");
        Thread.sleep(2000);
        WebElement lname=driver.findElement(By.xpath("//*[@id=\"lastName\"]"));
        lname.sendKeys("Navi");
        Thread.sleep(2000);
        WebElement email=driver.findElement(By.xpath("//*[@id=\"userEmail\"]"));
        wait.until(ExpectedConditions.visibilityOf(email));
        email.sendKeys("navi@gmail.com");
        Thread.sleep(2000);
        //radio button
        System.out.print("Enter your gender ");
        String gen="Male";
        if(gen.equals("Male"))
        {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("gender-radio-1"))).click();

        }
        else if(gen.equals("Female"))
        {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("gender-radio-2"))).click();
        }
        else
        {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("gender-radio-3"))).click();
        }

        Thread.sleep(2000);

        WebElement mobil=driver.findElement(By.xpath("//*[@id=\"userNumber\"]"));
        mobil.sendKeys("9025214090");
        Thread.sleep(2000);

        WebElement date= driver.findElement(By.xpath("//*[@id=\"dateOfBirthInput\"]"));
        date.click();
        System.out.println(date.getAttribute("value"));
        //Method 1
//         date.sendKeys(Keys.CONTROL,"a");
//        Thread.sleep(2000);
//        date.sendKeys(Keys.BACK_SPACE);
//        date.sendKeys("04 Jul 2005");
        Thread.sleep(2000);




        while (true)
        {
            String val="July 2005";
            WebElement monyear=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[1]/h2")));
            System.out.println(monyear.getText());

            if(val.equals(monyear.getText()))
            {
                break;
            }
            WebElement move = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button.react-datepicker__navigation--previous")
                    )
            );
            move.click();
        }

        WebElement chooseDate= driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[2]/div[2]/div[2]/div[2]"));
        chooseDate.click();
        Thread.sleep(2000);
        WebElement subject=driver.findElement(By.xpath("//*[@id=\"subjectsInput\"]"));
        subject.sendKeys("Form Assignment");
        Thread.sleep(2000);
        // hobbies

        WebElement sports = driver.findElement(By.id("hobbies-checkbox-1"));
        WebElement reading = driver.findElement(By.id("hobbies-checkbox-2"));
        WebElement music = driver.findElement(By.id("hobbies-checkbox-3"));

        sports.click();
        reading.click();
        music.click();







    }
}
