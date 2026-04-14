package com.pluralsight;

import java.util.Scanner;

public class HighscoreWinDisplay {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Please enter a game score ( [Team1]:[Team2]|[Score1]:[Score2] )");
        String rawData = scanner.nextLine().trim();

        displayWinner(rawData);
    }

    public static void displayWinner(String rawData) {

        String[] splitData = rawData.split("\\|");

        String[] splitTeamData = splitData[0].split(":");
        String[] splitScoreData = splitData[1].split(":");

        if (Integer.parseInt(splitScoreData[0]) > Integer.parseInt(splitScoreData[1])) {
            System.out.println("Winner: " + splitTeamData[0]);
        } else {
            System.out.println("Winner: " + splitTeamData[1]);
        }
    }

}
