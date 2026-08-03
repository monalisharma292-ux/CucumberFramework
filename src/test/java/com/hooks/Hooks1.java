package com.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks1 {
	@Before
	public void setup() {
		System.out.println("browser open");
	}
	@After
	public void tearDown() {
		System.out.println("browser closed");
	}
}
