Feature: Shopping
  Background: Navegar a Shopping page
    Given El usuario inicia sesión en la página de shopping

  @regression @smoke
  Scenario: Verificar la UI
    Then El usuario verifica que la UI de Shopping tenga los elementos correctos

