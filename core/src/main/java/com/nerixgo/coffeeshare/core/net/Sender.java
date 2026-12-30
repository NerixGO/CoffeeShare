package com.nerixgo.coffeeshare.core.net;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public final class Sender {
    public void send(String host, int port, String text) throws IOException {
        try (Socket socket = new Socket(host, port)) {

            OutputStream out = socket.getOutputStream();
            byte[] data = text.getBytes(StandardCharsets.UTF_8);
            out.write(data);
        }
    }
}
