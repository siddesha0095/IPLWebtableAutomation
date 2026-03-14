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
import java.util.List;

public class IPLautomationOptimizedcode {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver wd = new ChromeDriver(options);

        wd.get("https://www.iplt20.com/points-table/men/2024");

        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));

        // Locate main table
        WebElement table = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("ih-td-tab")));

        // Locate tbody
        WebElement tbody = table.findElement(By.id("pointsdata"));

        // Locate rows
        List<WebElement> tableRows = tbody.findElements(By.tagName("tr"));

        List<Team> teamList = new ArrayList<>();

        for (WebElement row : tableRows) {

            List<WebElement> columns = row.findElements(By.tagName("td"));

            double nrr = Double.parseDouble(columns.get(7).getText());
            int pts = Integer.parseInt(columns.get(10).getText());

            Team team = new Team(
                    columns.get(0).getText(), // Position
                    columns.get(2).getText(), // Team Name
                    nrr,
                    pts
            );

            teamList.add(team);
        }

        Team winner = getTopTeamBasedOnPointsAndNRR(teamList);

        System.out.println("Top Team Based On Points + NRR : ");
        System.out.println(winner);

        wd.quit();
    }


    /**
     * Returns the team which should be ranked highest based on IPL rules.
     *
     * IPL ranking logic:
     * 1. Team with highest points
     * 2. If multiple teams have same points → highest NRR
     *
     * Stream Flow Explanation:
     *
     * teamList.stream()
     *      → Converts List<Team> to Stream<Team>
     *
     * max(Comparator...)
     *      → Finds the maximum element based on comparison logic
     *
     * Comparator.comparingInt(Team::getPoints)
     *      → Compare based on points first
     *
     * thenComparingDouble(Team::getNrr)
     *      → If points are equal, compare NRR
     *
     * orElse(null)
     *      → Return null if list is empty
     *
     */
    public static Team getTopTeamBasedOnPointsAndNRR(List<Team> teamList) {

        return teamList.stream()

                // Find team with maximum points first
                // If tie → compare NRR
                .max(
                        Comparator
                                .comparingInt(Team::getPoints)
                                .thenComparingDouble(Team::getNrr)
                )

                .orElse(null);
    }
}