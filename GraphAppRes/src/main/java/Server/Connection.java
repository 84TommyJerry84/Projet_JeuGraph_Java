/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Server;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

/**
 *
 * @author User
 */
public class Connection implements Runnable{
    
    Server server;
    ServerSocket serverSocket;
    
    public Connection(Server server) {
        this.server = server;
        try {
            this.serverSocket = new ServerSocket(server.getPort());
        } catch(IOException e) {
            e.getMessage();
        }
    }
    
    @Override
    public void run() {
        while(true) {
            try {
                Socket socketNewClient = serverSocket.accept();
                ConnectedClient newClient = new ConnectedClient(socketNewClient, server);
                server.addClient(newClient);
                Thread threadNewClient = new Thread(newClient);
                threadNewClient.start();
            } catch(IOException e) {
                e.getMessage();
            }
        }
    }
}
