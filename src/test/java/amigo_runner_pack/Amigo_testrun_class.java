package amigo_runner_pack;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/resources/Cucum_feature"} , 
plugin = {"json:target/cucumber.json"}, // Responsible for generate HTML reports
glue = "amigo_step_pack")
//tags= {“@Test Scenario name"})

public class Amigo_testrun_class extends AbstractTestNGCucumberTests{

}
