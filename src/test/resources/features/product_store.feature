# language: es

Característica: Product - Store

  Esquema del escenario: Validación del precio de un producto
    Dado que estoy en la página de la tienda
    Y me logueo con mi usuario "tu_usuario" y clave "tu_contraseña"
    Cuando navego a la categoría "Clothes" y subcategoría "Men"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo de precios en el carrito

    Ejemplos:
    | usuario       | clave        | categoria | subcategoria |
    | sharonmantillapereyra@gmail.com    | P@ssword1@20_25| Clothes   | Men          |
    | invalido_user | clave_erronea| Clothes   | Men          |
    | tu_usuario    | tu_contraseña| Autos     | Sedan        |