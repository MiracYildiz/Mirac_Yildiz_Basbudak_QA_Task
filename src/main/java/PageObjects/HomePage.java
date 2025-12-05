
package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By companyMenu = By.xpath("//a[contains(text(),'Company')]");
    By careersLink = By.xpath("//a[contains(text(),'Careers')]");

    public boolean isHomePageOpened() {
        return driver.getTitle().contains("Insider");
    }

    public void navigateToCareers() {
        driver.findElement(companyMenu).click();
        driver.findElement(careersLink).click();
    }
}
