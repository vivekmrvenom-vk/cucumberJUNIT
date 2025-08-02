package cuctestrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features={"C:\\Users\\vivek\\Documents\\workspace-spring-tools-for-eclipse-4.31.0.RELEASE\\cucumberJUNIT\\AllfeaturesJUNIT\\login1.feature"},
		glue={"cucumberJUNIT"}
		)
public class Junittestrunner {

}
