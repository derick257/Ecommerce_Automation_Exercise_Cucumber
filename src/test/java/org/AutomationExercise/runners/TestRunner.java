package org.AutomationExercise.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.AutomationExercise.utills.ExcelUtility;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

@CucumberOptions(
        features = "src/test/resources/features/search.feature",
        glue = {"org.AutomationExercise.stepDefinitions", "org.AutomationExercise.hooks"},
        plugin ={"pretty", "html:target/cucumber_report.html",
                "rerun:target/scenarioFailed_report.txt"},
        monochrome = true,
        publish = true
)


public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)   // 🔑 parallel = true
    public Object[][] scenarios() {
        return super.scenarios();    // uses Cucumber’s built-in scenario provider
    }

}
