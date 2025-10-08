package com.nttdata.store.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.nttdata.store.steps", "com.nttdata.store.hooks"},
        plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"},
        tags = "",
        monochrome = true
)

public class TestRunner { }
