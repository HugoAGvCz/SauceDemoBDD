package steps;

import io.cucumber.java.en.Then;
import pages.FooterPage;

public class FooterStepDefinitions {
    private FooterPage footer = new FooterPage();

    @Then("El usuario verifica que los links sean correctos {string}, {string}, {string}")
    public void verifySocialMediaLinks(String twitterUrl, String facebookUrl, String linkedinUrl) {
        footer.verifySocialMediaBtn(twitterUrl, facebookUrl, linkedinUrl);
    }
}
