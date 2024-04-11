/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Client;

import Common.Message;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.net.Socket;;

/**
 *
 * @author User
 */
public class ClientReceive implements Runnable {

    private Client client;
    private ObjectInputStream in;
    private Socket socket;
    
    public ClientReceive(Client client, Socket socket) {
        this.client = client;
        this.socket = socket;
    }
    
    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
        } catch(IOException e) {
            e.getMessage();
        }
        boolean isActive = true ;
        while(isActive) {
            try {
                Message mess = (Message) in.readObject();
                if (mess != null) {
                this.client.messageReceived(mess);
                } else {
                    isActive = false;
                }
            } catch(IOException | ClassNotFoundException e) {
                e.getMessage();
            }
        }
        client.disconnectedServer();
    }
    
}
