package com.swaglabs.automation.features;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.swaglabs.automation.steps",
        plugin = {"pretty", "html:target/cucumber-reports"},
        tags = "@login"
)
public class TestRunner {
}