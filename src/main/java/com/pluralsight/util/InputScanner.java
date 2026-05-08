package com.pluralsight.util;

import java.util.Scanner;

public class InputScanner {
    public static String stringUserInput(){
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }
}
