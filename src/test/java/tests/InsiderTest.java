package tests;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import PageObjects.*;
import utility.DriverFactory;

import static org.testng.Assert.*;

public class InsiderTest {
    WebDriver driver;
    HomePage homePage;
    CareersPage careersPage;
    QAPage qaPage;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();
    }

    @Test(priority = 1)
    public void verifyHomePage() {
        driver.get("https://useinsider.com/");
        homePage = new HomePage(driver);
        assertTrue(homePage.isHomePageOpened(), "Home page couldn't open.");
    }

    @Test(priority = 2)
    public void verifyCareersPage() {
        homePage.navigateToCareers();
        careersPage = new CareersPage(driver);
        assertTrue(careersPage.isCareersPageDisplayed());
        assertTrue(careersPage.areSectionsVisible());
    }

    @Test(priority = 3)
    public void filterQAJobs() {
        qaPage = new QAPage(driver);
        qaPage.navigateToQAJobs();
        qaPage.filterJobs();
        assertTrue(qaPage.areJobDetailsValid(), "Job details couldn't match filter.");
    }


    @Test(priority = 4, dependsOnMethods = {"filterQAJobs"})
    public void checkViewRoleRedirection() {
        assertTrue(qaPage.clickViewRoleAndVerifyRedirect(), "Couldn't redirect to application form.");
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}