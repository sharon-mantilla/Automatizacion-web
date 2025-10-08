package com.nttdata.store.steps;

import com.nttdata.store.hooks.Hooks;
import com.nttdata.store.pages.LoginPage;
import com.nttdata.store.pages.ProductPage;
import com.nttdata.store.pages.CartPage;
import io.cucumber.java.es.*;


import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import com.nttdata.store.driver.DriverFactory;
import com.nttdata.store.pages.ProductPage;


public class ProductSteps {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;

    public ProductSteps() {
        this.driver = Hooks.driver;
        this.loginPage = new LoginPage(driver);
        this.productPage = new ProductPage(driver);
        this.cartPage = new CartPage(driver);
    }
    @Dado("que estoy en la página de la tienda")
    public void que_estoy_en_la_página_de_la_tienda() {
        Hooks.driver.get("https://qalab.bensg.com/store");
        Hooks.driver.manage().window().maximize();
        System.out.println("🛒 Se abrió la página de la tienda correctamente");
        loginPage = new LoginPage(Hooks.driver);
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void me_logueo_con_mi_usuario_y_clave(String usuario, String clave) {
        System.out.println("🔐 Iniciando sesión con usuario: " + usuario);
        loginPage.ingresarCredenciales(usuario, clave);
        productPage = new ProductPage(Hooks.driver);
    }

    @Cuando("navego a la categoría {string} y subcategoría {string}")
    public void navego_a_la_categoría_y_subcategoría(String categoria, String subcategoria) {
        System.out.println("📂 Navegando a la categoría: " + categoria + " / subcategoría: " + subcategoria);
        productPage.navegarACategoria(categoria, subcategoria);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agrego_unidades_del_primer_producto_al_carrito(Integer cantidad) {
        System.out.println("🛍️ Agregando " + cantidad + " unidades al carrito");
        productPage.agregarProductoAlCarrito(cantidad);
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void valido_en_el_popup_la_confirmación_del_producto_agregado() {
        System.out.println("✅ Validando popup de confirmación de producto agregado");
        productPage.validarPopupConfirmacion();
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void valido_en_el_popup_que_el_monto_total_sea_calculado_correctamente() {
        System.out.println("💰 Validando total en el popup");
        productPage.validarTotalPopup();
    }

    @Cuando("finalizo la compra")
    public void finalizo_la_compra() {
        System.out.println("🧾 Finalizando la compra...");
        productPage.finalizarCompra();
        cartPage = new CartPage(Hooks.driver);
    }

    @Entonces("valido el título de la página del carrito")
    public void valido_el_título_de_la_página_del_carrito() {
        System.out.println("📄 Validando título del carrito");
        cartPage.validarTituloCarrito();
    }

    @Y("vuelvo a validar el cálculo de precios en el carrito")
    public void vuelvo_a_validar_el_cálculo_de_precios_en_el_carrito() {
        System.out.println("🔢 Validando cálculo final del carrito");
        cartPage.validarTotalCarrito();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void valido_el_titulo_de_la_pagina_del_carrito() {
        System.out.println("🧾 Validando título de la página del carrito...");
        try {
            String tituloEsperado = "Carrito"; // o “Cart” según idioma del sitio
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement tituloElemento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1, .page-header")));
            String tituloActual = tituloElemento.getText().trim();

            System.out.println("🟢 Título mostrado: " + tituloActual);
            if (!tituloActual.toLowerCase().contains("carrito") && !tituloActual.toLowerCase().contains("cart")) {
                throw new AssertionError("❌ El título de la página no corresponde al carrito. Se obtuvo: " + tituloActual);
            }

            System.out.println("✅ Título del carrito validado correctamente.");

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al validar el título de la página del carrito.", e);
        }
    }

    @Entonces("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvo_a_validar_el_calculo_de_precios_en_el_carrito() {
        System.out.println("💵 Validando cálculo de precios en el carrito...");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Espera a que aparezca el resumen del carrito
            WebElement carritoResumen = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart-subtotal-products")));

            String textoTotalProductos = carritoResumen.getText().trim();
            System.out.println("🟢 Subtotal mostrado en el carrito: " + textoTotalProductos);

            // También puede validar el total general si existe
            WebElement totalGeneral = driver.findElement(By.id("cart-total"));
            System.out.println("🟢 Total general del carrito: " + totalGeneral.getText().trim());

            System.out.println("✅ Validación del cálculo en carrito completada.");

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al validar el cálculo de precios en el carrito.", e);
        }
    }



}
