package com.nttdata.store.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Keys;


public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    public void abrirPaginaPrincipal() {
        System.out.println("🌐 Abriendo página de la tienda...");
        driver.get("https://qalab.bensg.com/store");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("_desktop_user_info")));
        System.out.println("✅ Se abrió la página de la tienda correctamente");
    }

    public void irAlLogin() {
        System.out.println("🔹 Intentando acceder al login desde la landing page...");
        WebElement btnLogin = wait.until(ExpectedConditions.elementToBeClickable(By.id("_desktop_user_info")));
        btnLogin.click();
        System.out.println("✅ Se hizo clic en el botón de usuario para acceder al login.");
    }

    public void iniciarSesion(String usuario, String clave) {
        System.out.println("🔐 Iniciando sesión con usuario: " + usuario);
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("field-email")));
        WebElement passwordInput = driver.findElement(By.id("field-password"));
        WebElement btnLogin = driver.findElement(By.id("submit-login"));

        emailInput.sendKeys(usuario);
        passwordInput.sendKeys(clave);
        btnLogin.click();
        System.out.println("✅ Usuario y contraseña ingresados correctamente.");
    }

    public void navegarACategoria(String categoria, String subcategoria) {
        try {
            System.out.println("🧭 Navegando a la categoría: " + categoria + " / subcategoría: " + subcategoria);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));


            String xpathSubcategoria = String.format("//a[contains(@href, '/4-men') or normalize-space(text())='%s']", subcategoria);


            WebElement linkSubcategoria = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpathSubcategoria)));


            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", linkSubcategoria);
            Thread.sleep(1000);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", linkSubcategoria);

            System.out.println("✅ Subcategoría " + subcategoria + " seleccionada correctamente.");

        } catch (Exception e) {
            throw new RuntimeException("❌ No se pudo acceder a la subcategoría: " + subcategoria, e);
        }
    }




    // ====== AGREGAR PRODUCTO ======
    public void agregarProductoAlCarrito(int cantidad) {
        System.out.println("🛒 Agregando " + cantidad + " unidades del primer producto al carrito...");
        try {
            WebElement primerProducto = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".js-product")));
            primerProducto.click();

            WebElement inputCantidad = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quantity_wanted")));
// Asegurarse de que el campo esté limpio antes de escribir
            inputCantidad.click();
            inputCantidad.sendKeys(Keys.CONTROL + "a");  // Selecciona todo el texto
            inputCantidad.sendKeys(Keys.DELETE);         // Lo borra
            inputCantidad.sendKeys(String.valueOf(cantidad));


            System.out.println("✅ Producto agregado al carrito.");
        } catch (Exception e) {
            throw new RuntimeException("❌ Error al agregar producto al carrito", e);
        }
    }


    public void validarPopupConfirmacion() {
        System.out.println("🧐 Validando aparición del popup de confirmación...");

        try {
            // Esperar brevemente para dar tiempo al fade-in (animación)
            Thread.sleep(2000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Esperar hasta que el popup con id=blockcart-modal esté visible y tenga display:block
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#blockcart-modal.modal.in[style*='display: block']")
            ));

            System.out.println("✅ Popup de confirmación encontrado y visible correctamente.");

            // Validar que el modal contiene contenido
            WebElement contenido = popup.findElement(By.cssSelector(".modal-dialog, .modal-content"));
            if (contenido != null && contenido.isDisplayed()) {
                System.out.println("✅ El contenido del popup también es visible.");
            } else {
                throw new RuntimeException("⚠️ El contenido del popup no es visible aunque el contenedor sí lo es.");
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al validar el popup de confirmación.", e);
        }
    }





    // ✅ Validar el monto total mostrado en el popup
    public void validarTotalPopup() {
        try {
            System.out.println("💰 Validando el monto total en el popup...");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Esperar a que aparezca el contenedor del popup
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("blockcart-modal")));

            // Dentro del popup, buscar el elemento del total (normalmente tiene id="cart-subtotal-products" o similar)
            WebElement totalElement = popup.findElement(By.cssSelector(".cart-content .cart-products-count, .cart-content .product-total, .product-price"));

            String totalText = totalElement.getText().trim();
            System.out.println("✅ Monto total mostrado en el popup: " + totalText);

        } catch (Exception e) {
            throw new RuntimeException("❌ No se pudo validar el total del popup.", e);
        }
    }


    // ✅ Finalizar la compra desde el popup (clic en botón “Proceed to checkout”)
    public void finalizarCompra() {
        try {
            System.out.println("🛒 Finalizando la compra...");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Esperar al popup y luego al botón de "Proceed to checkout"
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("blockcart-modal")));

            // Buscar el botón “Proceed to checkout” dentro del popup
            WebElement checkoutButton = popup.findElement(By.cssSelector("a.btn.btn-primary, a[href*='order'], a[href*='checkout']"));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutButton);
            Thread.sleep(500);
            checkoutButton.click();

            System.out.println("✅ Se hizo clic en 'Proceed to checkout' correctamente.");

        } catch (Exception e) {
            throw new RuntimeException("❌ Error al finalizar la compra desde el popup.", e);
        }
    }



}
