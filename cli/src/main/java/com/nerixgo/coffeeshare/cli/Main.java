package com.nerixgo.coffeeshare.cli;

import com.nerixgo.coffeeshare.core.Version;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && (args[0].equals("--version") || args[0].equals("-v"))) {
            System.out.println("coffeeshare " + Version.VALUE);
            return;
        }

        System.out.println("args: " + args.length + ", Hello, World!");
    }
}
