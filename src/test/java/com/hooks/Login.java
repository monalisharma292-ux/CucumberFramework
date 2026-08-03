package com.hooks;

import java.sql.Driver;
import driverfactory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Login {

	@Before
	public void setup() {

		DriverFactory.initDriver();
		DriverFactory.getDriver().get("https://www.google.com");
		System.out.println("open");
	}

	@After
	public void TearDown() {
		DriverFactory.quitDriver();
		System.out.println("Closed");

	}
}
