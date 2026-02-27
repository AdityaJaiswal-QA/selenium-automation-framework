package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {

    WebDriver driver;

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By menuBtn = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");

    public void logout() throws InterruptedException {
        driver.findElement(menuBtn).click();
        Thread.sleep(2000);
        driver.findElement(logoutLink).click();
    }
}