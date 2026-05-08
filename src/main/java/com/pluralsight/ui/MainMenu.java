package com.pluralsight.ui;

import com.pluralsight.util.InputScanner;

public class MainMenu {
    public static void welcomeScreen(){
        System.out.println("Welcome to your personal watchlist app.");
    }
    public static void mainMenuScreen(){
        System.out.println("1) Go to movie watchlist menu.");
        System.out.println("2) Go to Tv Show watchlist menu.");
        System.out.println("3) Go to Anime watchlist menu.");
        System.out.println("4) Exit");
    }
    public static void mainMenuOptions(){
        boolean isFinished = false;

        while(!isFinished){
            String input = InputScanner.stringUserInput();
            switch(input){
                case "1"://goes to movie watchlist

                case "2"://goes to tv show watchlist
                case "3"://goes to anime watchlist
                case "4"://exits menu
                default:
                    System.out.println("Invalid input, try again.");
            }
        }

    }
}
