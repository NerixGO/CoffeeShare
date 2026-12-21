package com.nerixgo.coffeeshare.cli;

import com.nerixgo.coffeeshare.core.Version;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(
        name = "coffeeshare",
        version = "coffeeshare " + Version.VALUE,
        mixinStandardHelpOptions = true,
        subcommands = {SendCommand.class, ReceiveCommand.class})
public class Main implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello from CoffeeShare");
    }

    public static void main(String[] args) {
        new CommandLine(new Main()).execute(args);
    }
}
