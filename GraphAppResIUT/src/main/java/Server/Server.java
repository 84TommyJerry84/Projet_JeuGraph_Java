/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Server;

import Common.Message;
import java.util.List;
import java.util.ArrayList;
import java.lang.Thread;

/**
 *
 * @author User
 */
public class Server {
    
    private ConnectedClient client;
    private int port;
    
    public Server(int port) {
        this.port = port;
        Thread threadConnection = new Thread(new Connection(this));
        threadConnection.start();
    }
    
    public void addClient(ConnectedClient newClient) {
        this.client = newClient;
    }
    
    /*
    public int broadcastMessage(Message mess, int id) {
        for (ConnectedClient client : clients) {
        if (client.getId() != id) {
            client.sendMessage(mess);
        }
}
        return id;
    }
    */
    
    public ConnectedClient disconnectedClient(ConnectedClient discClient) {
       
        return discClient;
    }

    
    public int getPort() {
        return this.port;
    }
    
}
