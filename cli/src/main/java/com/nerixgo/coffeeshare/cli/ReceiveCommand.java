package com.nerixgo.coffeeshare.cli;

import picocli.CommandLine.Command;

@Command(name = "receive", mixinStandardHelpOptions = true, description = "Receive files from another device")
public class ReceiveCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("receive: not implemented yet");
    }
}
