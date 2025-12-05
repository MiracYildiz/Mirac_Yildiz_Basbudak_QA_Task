
package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CareersPage {
    WebDriver driver;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
    }


    private By locationsSection = By.id("career-our-location");
    private By teamsSection = By.id("career-find-our-calling");
    private By lifeAtInsiderSection = By.xpath("//*[contains(text(),'Life at Insider') or contains(@class, 'life-slider')]");


    public boolean isCareersPageDisplayed() {
        return driver.getTitle().contains("Careers");
    }

    public boolean isLocationsSectionVisible() {
        WebElement locations = driver.findElement(locationsSection);
        return locations.isDisplayed();
    }

    public boolean isTeamsSectionVisible() {
        WebElement teams = driver.findElement(teamsSection);
        return teams.isDisplayed();
    }

    public boolean isLifeAtInsiderSectionVisible() {
        WebElement life = driver.findElement(lifeAtInsiderSection);
        return life.isDisplayed();
    }

    public boolean areSectionsVisible() {
        return isLocationsSectionVisible() &&
                isTeamsSectionVisible() &&
                isLifeAtInsiderSectionVisible();
    }
}
