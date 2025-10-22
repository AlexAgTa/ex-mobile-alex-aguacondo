# language: es
@login
Característica: Login en SwagLabs Mobile
  Como usuario de SwagLabs Mobile
  Quiero poder iniciar sesión en la aplicación
  Para acceder a los productos disponibles

  @login_exitoso
  Escenario: Login exitoso en SwagLabs Mobile
    Dado que el usuario está en la pantalla de login
    Cuando ingresa credenciales válidas
    Entonces debería ver el título "PRODUCTS"
    Y debería ver al menos un producto en la lista