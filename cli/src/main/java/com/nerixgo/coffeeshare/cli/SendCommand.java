package com.nerixgo.coffeeshare.cli;

import com.nerixgo.coffeeshare.core.net.Sender;
import java.io.IOException;
import java.util.Scanner;
import picocli.CommandLine.Command;

@Command(name = "send", mixinStandardHelpOptions = true, description = "Send files, folders or text to another device")
public class SendCommand implements Runnable {

    @Override
    public void run() {
        Scanner input = new Scanner(System.in);
        Sender sender = new Sender();

        String ip = "127.0.0.1";

        System.out.print("Text: ");
        String text = input.nextLine();

        try {
            sender.send(ip, 5000, text);
        } catch (IOException e) {
            System.err.println("send failed: " + e.getMessage());
        }
    }
}
