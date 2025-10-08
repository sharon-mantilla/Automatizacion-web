package com.nttdata.store.hooks;

import com.nttdata.store.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        System.out.println("🚀 Iniciando navegador...");
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        System.out.println("🧹 Cerrando navegador...");
        DriverFactory.quitDriver();

    }
}
