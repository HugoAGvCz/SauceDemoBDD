Feature: Footer
  Background: Navegar a Shopping page
    Given El usuario inicia sesión en la página de shopping

  @regression
  Scenario: Verificar los links del footer
    Then El usuario verifica que los links sean correctos "https://twitter.com/saucelabs", "https://www.linkedin.com/company/sauce-labs/", "https://www.facebook.com/saucelabs"
