package com.jupiter.pages;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class htmlTablePage {
    private WebDriver driver;

    public void loginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    public By table = By.id("customers");

    public void printTableData() {
        WebElement table = driver.findElement(By.id("myTable"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() > 0) {
                String name = cells.get(0).getText();
                String age = cells.get(1).getText();
                System.out.println(name + " - " + age);
            }
        }
    }
}
