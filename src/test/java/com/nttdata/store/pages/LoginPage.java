package com.nttdata.store.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void ingresarCredenciales(String usuario, String contrasena) {
        System.out.println("🌐 Intentando acceder al login desde la landing page...");


        By botonUsuario = By.id("_desktop_user_info");
        wait.until(ExpectedConditions.elementToBeClickable(botonUsuario)).click();
        System.out.println("✅ Se hizo clic en el botón de usuario para acceder al login.");


        By campoEmail = By.id("field-email");
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoEmail));


        driver.findElement(By.id("field-email")).sendKeys(usuario);
        driver.findElement(By.id("field-password")).sendKeys(contrasena);
        System.out.println("🧩 Usuario y contraseña ingresados correctamente.");


        By botonLogin = By.id("submit-login");
        wait.until(ExpectedConditions.elementToBeClickable(botonLogin)).click();
        System.out.println("🚀 Inicio de sesión completado.");
    }
}
