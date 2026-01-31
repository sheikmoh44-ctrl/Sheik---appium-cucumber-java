package com.swaglab.utility;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionMethods {

	public static void elementSendkeys(WebElement element, String data) {
		element.sendKeys(data);
	}

	public static String getText(WebElement element) {
		return element.getText();
	}

	public WebElement visibilityOfElement(String xpath) {
		WebDriverWait wait = new WebDriverWait(SessionManager.getDriver(), Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}

	public static void swipe() {
		Dimension size = SessionManager.getDriver().manage().window().getSize();
		int width = size.getWidth();
		int height = size.getHeight();

		int centerx = width / 2;
		int startY = (int) (height * 0.80);
		int endY = (int) (height * 0.20);

		PointerInput pointerInput = new PointerInput(Kind.TOUCH, "finger1");
		Sequence sequence = new Sequence(pointerInput, 0);

		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(1), Origin.viewport(), centerx, startY));
		sequence.addAction(pointerInput.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		sequence.addAction(new Pause(pointerInput, Duration.ofMillis(200)));
		sequence.addAction(pointerInput.createPointerMove(Duration.ofMillis(600), Origin.viewport(), centerx, endY));
		sequence.addAction(pointerInput.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		RemoteWebDriver remoteWebdriver = (RemoteWebDriver) SessionManager.getDriver();
		remoteWebdriver.perform(Arrays.asList(sequence));

	}

}
