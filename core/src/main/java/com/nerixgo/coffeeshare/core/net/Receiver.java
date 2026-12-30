package com.nerixgo.coffeeshare.core.net;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public final class Receiver {
    public void receive(int port) throws IOException {
        try (ServerSocket server = new ServerSocket(port);
                Socket client = server.accept()) {

            InputStream in = client.getInputStream();

            int b = in.read();

            while (b != -1) {
                System.out.print((char) b);
                b = in.read();
            }

            System.out.println();
        }
    }
}
