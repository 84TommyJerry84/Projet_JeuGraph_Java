/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Server;

import Common.Message;
import java.net.Socket;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.lang.ClassNotFoundException;

/**
 *
 * @author User
 */
public class ConnectedClient implements Runnable{
    
    private static int idCounter;
    private final int id;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private Server server;
    
    public ConnectedClient(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
        this.id = idCounter;
        idCounter += 1;
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            System.out.println("Nouvelle connexion, id = " + id);
        } catch(IOException e) {
            e.getMessage();
        }
    }
    
    public void sendMessage(Message mess) {
        try {
            this.out.writeObject(mess);
            this.out.flush();
        } catch(IOException e) {
            e.getMessage();
        }
    }
    
    public int getId() {
        return this.id;
    }
    
    public void closeClient() {
        try {
            this.in.close();
            this.out.close();
            this.socket.close();
        } catch(IOException e) {
            e.getMessage();
        }
    }
    
    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
        } catch(IOException e) {
            e.getMessage();
        }
        boolean isActive = true;
        while(isActive) {
            try {
                Message mess = (Message) in.readObject();
                if(mess != null) {
                    mess.setSender(String.valueOf(id));
                    server.broadcastMessage(mess, id);
                } else {
                    throw new IOException("Client déconnecté");
                }
            } catch(IOException | ClassNotFoundException e) {
                e.getMessage();
                server.disconnectedClient(this);
                isActive = false;
            }
        }
    }
}
