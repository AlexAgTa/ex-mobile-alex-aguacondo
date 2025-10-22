package com.swaglabs.automation.steps;

import com.swaglabs.automation.pages.LoginPage;
import com.swaglabs.automation.pages.ProductsPage;
import com.swaglabs.automation.utils.AppiumConfig;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

public class LoginSteps {
    private AndroidDriver<WebElement> driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;

    @Before
    public void setup() throws Exception {
        driver = AppiumConfig.setupDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Dado("que el usuario está en la pantalla de login")
    public void elUsuarioEstaEnLaPantallaDeLogin() {
        // La app inicia en la pantalla de login, no necesitamos hacer nada aquí
    }

    @Cuando("ingresa credenciales válidas")
    public void ingresaCredencialesValidas() {
        // Usando el usuario standard_user que aparece en la pantalla de login
        loginPage.login("standard_user", "secret_sauce");
    }

    @Entonces("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        Assert.assertTrue("El título de la página no es visible", productsPage.isTitleVisible());
        Assert.assertEquals("El título no coincide", titulo, productsPage.getTitle());
    }

    @Y("debería ver al menos un producto en la lista")
    public void deberiaVerAlMenosUnProducto() {
        Assert.assertTrue("No hay productos visibles en la lista", productsPage.hasProducts());
        Assert.assertTrue("La lista de productos está vacía", productsPage.getProductCount() > 0);
    }
}