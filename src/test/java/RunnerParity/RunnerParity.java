package RunnerParity;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = { "src/test/resources/features//01_Login.feature",
    		"src/test/resources/features//02_AddProduct.feature"
    },
    		glue = "StepDefinition",
    				tags = "@ValidLogin or @InvalidLogin",
    				 plugin = {
    					       "pretty",
    					        "html:target/report.html"}
   )

public class RunnerParity {

}
