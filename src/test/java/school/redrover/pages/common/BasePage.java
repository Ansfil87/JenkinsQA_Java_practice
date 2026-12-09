package school.redrover.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.HomePage;


public class BasePage extends BaseModel {

    private final By jenkinsLogo = By.xpath("//a[@class='app-jenkins-logo']");

    public BasePage(WebDriver driver) {
        super(driver);

        PageFactory.initElements(getDriver(), this);
    }

    public HomePage goToHomePage() {
        getWait5().until(ExpectedConditions.elementToBeClickable(jenkinsLogo)).click();
        getWait5().until(ExpectedConditions.not(ExpectedConditions.urlContains("/job/")));

        return new HomePage(getDriver());
    }
}

