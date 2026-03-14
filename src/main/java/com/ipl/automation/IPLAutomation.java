package com.ipl.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class IPLAutomation {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");

		WebDriver wd = new ChromeDriver(options);
		wd.get("https://www.iplt20.com/points-table/men");

		// Wait until the table is visible
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));

		// Find teh Entire table
		By tableLocator = By.className("ih-td-tab");

		WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(tableLocator));

		// Locate the tbody with chaining of Webelemet

		By tobyLocator = By.id("pointsdata");

		WebElement tbody = table.findElement(tobyLocator);

		// 3 Now find the all teh table rows

		By tableRowLocator = By.tagName("tr");

		List<WebElement> tableRowLIst = tbody.findElements(tableRowLocator);

		//System.out.println(tableRowLIst.size());

		List<Team> teamList = new ArrayList<Team>();

		for (WebElement row : tableRowLIst) {

			By tableDataRowLocator = By.tagName("td");

			List<WebElement> tableDataList = row.findElements(tableDataRowLocator);

			//for (WebElement tableData : tableDataList) {
				// System.out.println(tableData.getText());

				Double nrr = Double.parseDouble(tableDataList.get(7).getText());
				int pts = Integer.parseInt(tableDataList.get(10).getText());
				Team team = new Team(tableDataList.get(0).getText(), tableDataList.get(2).getText(), nrr, pts);
				teamList.add(team);
		//	}
			
		}
////		for (Team t : teamList) {
////			System.out.println(t);
////		}
//		//Stream 101
//		//Transformation
//		teamList.stream()
//		.map(i->i.getTeamName())
//		.forEach(i->System.out.println(i));
//		
//		
//		teamList.stream() //transformation
//		.map(i->i.getPoints())//transformation
//		.forEach(i->System.out.println(i));//terminal -last
//		
//		//filetration
//		

		
		//max
		
		
	int maxpoints=	teamList.stream()// stream<Team> transformation 
		.mapToInt(i->i.getPoints()) //stream<Team> to stream<Int>
		.max()
		.orElse(0);
		
		System.out.println(maxpoints);
		
		teamList.stream()
		.filter(i->i.getPoints()==maxpoints)
		.map(i->i.getTeamName())
		.forEach(i->System.out.println(i));
		
		
		//yoy are supposed to print max nrr team with  max points
		
		Team  teamMaxNrr=teamList.stream()
		.filter(i->i.getPoints()==maxpoints)
		.max(Comparator.comparingDouble(i->i.getNrr())).orElse(null);
		
		System.out.println(teamMaxNrr);
		
		
		wd.quit();
		}
	

}