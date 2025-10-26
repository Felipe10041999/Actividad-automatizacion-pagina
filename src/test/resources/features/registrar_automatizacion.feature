#language:es
  #author: Felipe Mosquera

  Característica: Registro de producto en pagina de pruebas CommitQuality
    Como desarrollador de pruebas automatizadas
    Quiero registrar un producto aleatorio en la pagina de pruebas CommitQuality
    Para dejar registro de los productos que desee

    @RegitrarProducto

    Escenario: Verificar el registro exitoso de un producto
      Dado que el usuario se encuentre en la pagina de pruebas en el modulo de productos
      Cuando ingresa los datos necesario para el registro del producto:
        | name      | price  | date_stocked |
        | Zapatilla | 150000 | 10-10-2025   |
      Entonces Se debe verificar que el producto esté registrado en la tabla de productos
