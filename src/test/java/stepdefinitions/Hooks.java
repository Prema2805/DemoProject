package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class Hooks {
	@BeforeAll
	public static void beforeAll() {
		System.out.println("Before the first scenario");
		
	}
	
	@AfterAll
	public static void afterAll() {
		System.out.println("After the last scenario");
	}
	
	@Before
	public void before() {
		System.out.println("Before the each scenario");
		
	}
	
	@After
	public void after() {
		System.out.println("After the each scenario");
	}
	
	@BeforeStep
	public void beforeStem() {
		System.out.println("Before each step");
		
	}
	
	@AfterStep
	public void afterStep() {
		System.out.println("After each step");
	}
}
