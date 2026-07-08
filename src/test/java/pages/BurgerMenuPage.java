package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.BasePage;

import java.time.Duration;

public class BurgerMenuPage extends BasePage {
    private final By logoutButton = By.cssSelector("a#logout_sidebar_link");
    private final By aboutButton = By.xpath("//div//nav/a[text()='About']");

    @Override
    public void waitPageToLaod() {
        waitPage(logoutButton, this.getClass().getSimpleName());

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(3));
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
    }

    @Override
    public void verifyPage() {

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(logoutButton).isDisplayed()),
                () -> Assertions.assertTrue(find(aboutButton).isDisplayed())
        );
    }

    public void clickLogout() {
        find(logoutButton).click();
    }

    public void verifyAboutLink(String expectedUrl) {
        WebElement btnAbout = find(aboutButton);

        Assertions.assertAll(
                () -> Assertions.assertTrue(btnAbout.isDisplayed()),
                () -> Assertions.assertTrue(btnAbout.isEnabled()),
                () -> Assertions.assertEquals(btnAbout.getAttribute("href"), expectedUrl)
        );

    }
}
