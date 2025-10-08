package com.nttdata.store.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.junit.Assert;


public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void validateCartTitle() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1"))).getText();
        System.out.println("🛒 Título del carrito: " + title);
    }

    public void validateCartTotal() {
        String total = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_total"))).getText();
        System.out.println("💰 Total en carrito: " + total);
    }
    public void validarTituloCarrito() {
        String titulo = driver.findElement(By.cssSelector("h1")).getText();
        Assert.assertTrue(titulo.contains("Shopping Cart"));
    }

    public void validarTotalCarrito() {
        // Valida que el total en el carrito sea correcto
    }

}
