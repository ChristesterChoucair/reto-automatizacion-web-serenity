Feature: Flujos End-to-End de compra y autenticacion en SauceDemo

  Scenario Outline: Flujo E2E 1 - Compra exitosa de un producto en la tienda
    Given que el usuario abre la pagina de SauceDemo
    When inicia sesion y completa la compra del producto
      | usuario   | clave   | nombre   | apellido   | codigoPostal   |
      | <usuario> | <clave> | <nombre> | <apellido> | <codigoPostal> |
    Then deberia ver el mensaje de confirmacion "<mensajeConfirmacion>"

    Examples:
      | usuario       | clave        | nombre | apellido | codigoPostal | mensajeConfirmacion       |
      | standard_user | secret_sauce | Carlos | Castro   | 110111       | Thank you for your order! |

  Scenario Outline: Flujo E2E 2 - Intento de inicio de sesion con usuario bloqueado
    Given que el usuario abre la pagina de SauceDemo
    When intenta iniciar sesion con credenciales restringidas
      | usuario   | clave   |
      | <usuario> | <clave> |
    Then deberia ver el mensaje de alerta "<mensajeError>"

    Examples:
      | usuario         | clave        | mensajeError                                              |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.       |
