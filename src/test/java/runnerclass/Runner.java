package runnerclass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\LENOVO\\NewEclipseWorkspace\\saucedemo2\\src\\test\\resources\\Feature\\sample.feature",		
glue="stepdefinition")

public class Runner {

}
