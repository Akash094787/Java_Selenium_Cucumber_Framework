package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features= {".//features/login.feature"},
				glue= {"stepDefinitions"}
				 )

public class TestRun {
	
	

}
