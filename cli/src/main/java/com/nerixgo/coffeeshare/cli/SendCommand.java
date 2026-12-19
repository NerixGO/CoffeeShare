package com.nerixgo.coffeeshare.cli;

import picocli.CommandLine.Command;

@Command(name = "send", mixinStandardHelpOptions = true, description = "Send files, folders or text to another device")
public class SendCommand implements Runnable {
    
    @Override
    public void run() {
        System.out.println("send: not implemented yet");
    }
}