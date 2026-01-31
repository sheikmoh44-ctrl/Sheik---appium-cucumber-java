package com.swaglab.hooks;

import java.net.MalformedURLException;

import com.swaglab.utility.SessionManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class ScenarioHooks {
	@Before
	public void launchApp() throws MalformedURLException {
		SessionManager.launchDriver();
		
	}
	
	@After
	public void closeApp() {
		SessionManager.terminateDriver();
	}
}
