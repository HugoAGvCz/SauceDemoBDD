Feature: ItemDetails

  Background: Leer los detalles de los productos
    Given El usuario se va al detalle del producto "Sauce Labs Fleece Jacket"

  @regression @smoke
  Scenario: Verificar la UI del detalle del producto
    Then El usuario verifica que la UI del detalle de un producto sea correcta

  @regression
  Scenario: Regresar a la página de Shopping
    When El usuario da click en el botón back to products
    Then La aplicación redirige a la página de shopping