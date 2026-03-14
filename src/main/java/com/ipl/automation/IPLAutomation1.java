package com.ipl.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class IPLAutomation1 {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver wd = new ChromeDriver(options);
        wd.get("https://www.iplt20.com/points-table/men");

        // Get all rows of the points table
        List<WebElement> rows = wd.findElements(By.cssSelector("tbody#pointsdata tr"));

        String bestTeam = "";
        int maxPts = Integer.MIN_VALUE;
        double bestNRR = Double.NEGATIVE_INFINITY;

        for (WebElement row : rows) {
            // Extract team name
            String teamName = row.findElement(By.cssSelector("h2.ih-pt-cont")).getText();

            // Extract points (PTS column)
            int pts = Integer.parseInt(row.findElement(By.cssSelector("td.bt")).getText());

            // Extract NRR (Net Run Rate column)
            double nrr = Double.parseDouble(row.findElements(By.cssSelector("td.ng-binding")).get(5).getText());

            // Logic: choose team with highest PTS, break ties using NRR
            if (pts > maxPts || (pts == maxPts && nrr > bestNRR)) {
                maxPts = pts;
                bestNRR = nrr;
                bestTeam = teamName;
            }
        }

        System.out.println("Team with highest PTS (and highest NRR if tied): "
                + bestTeam + " | PTS=" + maxPts + " | NRR=" + bestNRR);

        wd.quit();
    }
}