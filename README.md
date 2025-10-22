# Prueba Técnica de Automatización Mobile con Appium

Este proyecto contiene la automatización de pruebas móviles para la aplicación SwagLabs Mobile usando Appium, Serenity BDD y Cucumber.

## Requisitos Previos

- Java JDK 11 o superior
- Maven
- Android SDK
- Appium Server
- Android Emulator o dispositivo físico
- La aplicación SwagLabs Mobile APK

## Estructura del Proyecto

El proyecto sigue el patrón de diseño Page Object Model (POM) y está estructurado de la siguiente manera:

```
src/
├── test/
│   ├── java/
│   │   └── com/
│   │       └── swaglabs/
│   │           └── automation/
│   │               ├── features/    # Test runners
│   │               ├── pages/       # Page Objects
│   │               ├── steps/       # Step definitions
│   │               └── utils/       # Utilidades y configuración
│   └── resources/
│       ├── features/   # Archivos .feature
│       └── app/        # APK de la aplicación
```

## Configuración

1. Descargar la APK de SwagLabs:
   ```bash
   mkdir -p src/test/resources/app
   curl -L https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk -o src/test/resources/app/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk
   ```

2. Configurar el emulador Android:
   - Crear un emulador Android con API 30 (o superior)
   - Nombre sugerido: Pixel_4_API_30

3. Iniciar Appium Server:
   ```bash
   appium
   ```

## Ejecución de Pruebas

Para ejecutar las pruebas, use el siguiente comando:

```bash
mvn clean verify
```

Los reportes se generarán en:
- Serenity: `target/site/serenity/index.html`
- Cucumber: `target/cucumber-reports/index.html`

## Casos de Prueba Implementados

1. Login Exitoso:
   - Verifica que un usuario puede iniciar sesión correctamente
   - Valida la presencia del título "PRODUCTS"
   - Verifica que existe al menos un producto listado

## Patrones y Prácticas Implementadas

- **Page Object Model**: Separación de la lógica de pruebas y la interacción con la UI
- **Screenplay Pattern**: A través de Serenity BDD
- **Cucumber**: Para escribir pruebas en lenguaje Gherkin
- **Factory Pattern**: Para la creación del driver de Appium
- **Clean Code**: Nombres descriptivos y código mantenible
- **BDD**: Desarrollo guiado por comportamiento