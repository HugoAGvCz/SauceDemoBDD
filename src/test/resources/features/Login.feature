Feature: Login

  Background: Precondición del login
    Given el usuario navega a la pagina del login

  @regression
  Scenario: Credenciales inválidas
    When El usuario escribe las credenciales "locked_out_user" con password "secret_sauce"
    Then Aparece el mensaje indica "Epic sadface: Sorry, this user has been locked out."

  @regression @smoke
  Scenario: Verificar UI
    Then El usuario verifica que la UI tenga los elementos correctos
