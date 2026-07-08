package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.xpath("//input[@value='Login']");
    private final By errorMessage = By.xpath("//h3[@data-test='error']");

    @Override
    public void waitPageToLaod() {
        waitPage(usernameInput, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(usernameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(passwordInput).isDisplayed()),
                () -> Assertions.assertTrue(find(loginButton).isDisplayed())
        );
    }

    public void fillLogin(String username, String password) {
        find(usernameInput).sendKeys(username);
        find(passwordInput).sendKeys(password);
        find(loginButton).click();
    }

    public void verifyErrorMessage(String expectedMessage) {
        final var errorLabel = find(errorMessage);
        Assertions.assertAll(
                () -> Assertions.assertTrue(errorLabel.isDisplayed()),
                () -> Assertions.assertEquals(errorLabel.getText(), expectedMessage)
        );
    }
}
