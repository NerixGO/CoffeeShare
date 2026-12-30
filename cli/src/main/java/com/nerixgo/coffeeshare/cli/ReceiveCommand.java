package com.nerixgo.coffeeshare.cli;

import com.nerixgo.coffeeshare.core.net.Receiver;
import java.io.IOException;
import picocli.CommandLine.Command;

@Command(name = "receive", mixinStandardHelpOptions = true, description = "Receive files from another device")
public class ReceiveCommand implements Runnable {

    @Override
    public void run() {
        Receiver receiver = new Receiver();

        System.out.println("Waiting on port 5000...");

        try {
            receiver.receive(5000);
        } catch (IOException e) {
            System.err.println("receive failed: " + e.getMessage());
        }
    }
}
