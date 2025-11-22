package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedbusAutomation {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions cdi = new ChromeOptions();
		cdi.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(cdi);
		wd.get("https://www.redbus.in");

		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(50));

		By byid = By.xpath("//div[contains(@class,\"srcDestWrapper\") and @role=\"button\"]");
		WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(byid));
		we.click();

		By searchPresent = By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchPresent));

		sendLocation(wd, wait, "Mumbai");
		sendLocation(wd, wait, "Pune");

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[contains(@class,\" searchButtonWrapper\")]"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),\"Primo Bus\")]"))).click();

		By sele = By.xpath("//span[contains(@class,\"subtitle\")]");

		WebElement ele = null;
		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(sele, "buses"))) {
			ele = wait.until(ExpectedConditions.visibilityOfElementLocated(sele));
		}
		System.out.println(ele.getText());

		// Bus lists
		By bustupper = By.xpath("//li[contains(@class,\"tupleWrapper\")]");
		By buslist = By.xpath(".//div[contains(@class,\"travelsName\")]");

		JavascriptExecutor js = (JavascriptExecutor) wd;

		while (true) {
			List<WebElement> bus = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bustupper));
			List<WebElement> endOfList = wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));

			if (!endOfList.isEmpty()) {
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", bus.get(bus.size() - 3));
		}
		List<WebElement> bus = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bustupper));
		for (WebElement bu : bus) {
			System.out.println(bu.findElement(buslist).getText());
		}
	}

	private static void sendLocation(WebDriver wd, WebDriverWait wait, String locationName) {
		WebElement edd = wd.switchTo().activeElement();
		edd.sendKeys(locationName);

		By searchLocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
		List<WebElement> searchList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchLocator, 1));

		WebElement locationResult = searchList.get(0);
		By locatioNameLocator = By.xpath(".//div[contains(@class,\"listHeader\")]");
		List<WebElement> ser = locationResult.findElements(locatioNameLocator);
		for (WebElement d : ser) {
			if (d.getText().equalsIgnoreCase(locationName)) {
				d.click();
				break;
			}

		}
	}

}
