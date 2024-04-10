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
    
    private List<ConnectedClient> clients;
    private int port;
    
    public Server(int port) {
        this.port = port;
        this.clients = new ArrayList<>();   //new ArrayList<ConnectedClient>() redondant ?
        Thread threadConnection = new Thread(new Connection(this));
        threadConnection.start();
    }
    
    public void addClient(ConnectedClient newClient) {
        this.clients.add(newClient);
        int id = newClient.getId();
        /* 
         * newClient.getId().toString() renvoie l'erreur 'int cannot be dereferenced'
         * On utilise donc la classe wrapper Integer pour outrepasser le passage par référence
         * src: https://www.tutorialspoint.com/how-to-fix-int-cannot-be-dereferenced-error-in-java
        */
        Message mess = new Message(Integer.toString(id), id+" vient de se connecter");
        broadcastMessage(mess, newClient.getId());
    }
    
    public int broadcastMessage(Message mess, int id) {
        for (ConnectedClient client : clients) {
        if (client.getId() != id) {
            client.sendMessage(mess);
        }
}
        return id;
    }
    
    public ConnectedClient disconnectedClient(ConnectedClient discClient) {
       
        return discClient;
    }
    
    public int getPort() {
        return this.port;
    }
    
}
