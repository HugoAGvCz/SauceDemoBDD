Feature: Burger Menu

  Background: Navegar a Shopping page
    Given El usuario inicia sesión y da click en el burger menu

  @regression
  Scenario: Cerrar sesión
    When el usuario da click en el botón de cerrar sesión
    Then se visualiza la UI de login

  @regression
  Scenario: Verificar link de About
    Then El usuario verifica que la opción About tenga el link correcto "https://saucelabs.com/"