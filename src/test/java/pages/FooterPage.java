package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.BasePage;

public class FooterPage extends BasePage {
    private final By twitterButton = By.xpath("//li//a[text()='Twitter']");
    private final By linkedinButton = By.xpath("//li//a[text()='LinkedIn']");
    private final By facebookButton = By.xpath("//li//a[text()='Facebook']");

    @Override
    public void waitPageToLaod() {}

    @Override
    public void verifyPage() {

    }

    public void verifySocialMediaBtn(
            String twitterUrl,
            String linkedinUrl,
            String facebookUrl
    ) {
        WebElement twitterBtn = find(twitterButton);
        WebElement linkedinBtn = find(linkedinButton);
        WebElement facebookBtn = find(facebookButton);

        Assertions.assertAll(
                () -> Assertions.assertTrue(twitterBtn.isDisplayed()),
                () -> Assertions.assertTrue(linkedinBtn.isDisplayed()),
                () -> Assertions.assertTrue(facebookBtn.isDisplayed()),

                () -> Assertions.assertTrue(twitterBtn.isEnabled()),
                () -> Assertions.assertTrue(linkedinBtn.isEnabled()),
                () -> Assertions.assertTrue(facebookBtn.isEnabled()),

                () -> Assertions.assertEquals(twitterBtn.getAttribute("href"), twitterUrl),
                () -> Assertions.assertEquals(linkedinBtn.getAttribute("href"), linkedinUrl),
                () -> Assertions.assertEquals(facebookBtn.getAttribute("href"), facebookUrl)
        );

    }
}
