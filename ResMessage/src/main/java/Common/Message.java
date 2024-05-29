package Common;

import java.io.*;
import java.net.*;

public class Message {
    private BufferedReader in;
    private PrintWriter out;
    private BufferedReader consoleInput;

    public Message(Socket socket) throws IOException {
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        consoleInput = new BufferedReader(new InputStreamReader(System.in));
    }

    public void receiveMessages(String sender) {
        new Thread(() -> {
            String inputLine;
            try {
                while ((inputLine = in.readLine()) != null) {
                    System.out.println(sender + ": " + inputLine);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void sendMessages() {
        String consoleInputLine;
        try {
            while ((consoleInputLine = consoleInput.readLine()) != null) {
                out.println(consoleInputLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

