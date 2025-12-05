
package PageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.TestUtility;

import java.time.Duration;
import java.util.List;


public class QAPage {
    WebDriver driver;
    WebDriverWait wait;
    List<WebElement> jobs;

    public QAPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private By acceptCookiesButton = By.id("wt-cli-accept-all-btn");
    private By seeAllQAJobsButton = By.xpath("//a[contains(text(),'See all QA jobs') or contains(text(),'See all jobs')]");
    private By locationFilter = By.xpath("//select[@name='filter-by-location']");
    private By departmentFilter = By.xpath("//select[@name='filter-by-department']");
    private By jobListItems = By.xpath("//div[contains(@class, 'position-list-item')]");
    private By positionTitle = By.xpath(".//p[contains(@class, 'position-title')]");
    private By departmentText = By.xpath(".//span[contains(@class, 'position-department')]");
    private By locationText = By.xpath(".//div[contains(@class, 'position-location')]");
    private By viewRoleButton = By.xpath(".//a[contains(text(),'View Role')]");


    private void acceptCookie() {
        wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
    }

    public void navigateToQAJobs() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
        acceptCookie();
        wait.until(ExpectedConditions.elementToBeClickable(seeAllQAJobsButton)).click();
    }


    public void filterJobs() {
        wait.until(ExpectedConditions.presenceOfElementLocated(locationFilter));
        Select locationDropdown = new Select(driver.findElement(locationFilter));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@name='filter-by-location']/option[contains(@class, \"istanbul-turkiye\")]")));
        locationDropdown.selectByVisibleText("Istanbul, Turkiye");
        wait.until(ExpectedConditions.presenceOfElementLocated(departmentFilter));
        TestUtility.waitForElementClickable(driver.findElement(departmentFilter));
        Select departmentDropdown = new Select(driver.findElement(departmentFilter));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@name='filter-by-department']/option[contains(@class, \"qualityassurance\")]")));
        departmentDropdown.selectByVisibleText("Quality Assurance");
    }

    public boolean areJobDetailsValid() {
        jobs = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(jobListItems));
        TestUtility.scrollDownBy(600);
        TestUtility.sleep(4000);
        for (int i = 0; i < jobs.size(); i++) {
            WebElement jobTitle = driver.findElement(jobListItems).findElement(positionTitle);
            TestUtility.waitForElementPresent(jobTitle);
            WebElement jobDepartment = driver.findElement(jobListItems).findElement(departmentText);
            TestUtility.waitForElementPresent(jobDepartment);
            WebElement jobLocation = driver.findElement(jobListItems).findElement(locationText);
            TestUtility.waitForElementPresent(jobLocation);
            String title = jobTitle.getText();
            String department = jobDepartment.getText();
            String location = jobLocation.getText();

            if (!title.contains("Quality Assurance") ||
                    !department.contains("Quality Assurance") ||
                    !location.contains("Istanbul")) {
                return false;
            }
        }
        return true;
    }

    public boolean clickViewRoleAndVerifyRedirect() {
        WebElement firstJob = driver.findElements(jobListItems).get(0);
        String originalWindow = driver.getWindowHandle();
        firstJob.findElement(viewRoleButton).click();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        boolean isLeverPage = driver.getCurrentUrl().contains("lever.co");
        return isLeverPage;
    }
}
