package testRunner1;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,features = {"./FeatureFiles1/FlightLogin.feature"},
glue = {"stepDefination1"},tags=("@data,@ValidData,@MultipleData not"),
plugin= {"pretty","html:target/FlightLoginreport/cucumber",
		"junit:target/FlightLoginreport/cucumber.xml",
		"json:target/FlightLoginreport/cucumber.json"})
public class AdminLoginFlight extends AbstractTestNGCucumberTests{

}
