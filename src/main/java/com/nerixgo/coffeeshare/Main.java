package com.nerixgo.coffeeshare;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--version") || args.length > 0 && args[0].equals("-v")) {
            System.out.println("CoffeeShare 0.1.0");
            return;
        }

        System.out.println("args: " + args.length + ", Hello, World!");

    }
}
