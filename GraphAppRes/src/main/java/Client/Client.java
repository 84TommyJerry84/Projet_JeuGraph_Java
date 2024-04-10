/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Client;

import Common.Message;
import java.net.Socket;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;


/**
 *
 * @author User
 */
public class Client {
    
    private int port;
    private String address;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    
    public Client(String adr, int port) {
        this.address = adr;
        this.port = port;
        try {
            socket = new Socket(adr, port);
            out = new ObjectOutputStream(socket.getOutputStream());
            ClientSend sender = new ClientSend(out, socket);
            ClientReceive receiver = new ClientReceive(this, socket);
            Thread threadSender = new Thread(sender);
            threadSender.start();
            Thread threadReceiver = new Thread(receiver);
            threadReceiver.start();
        } catch(IOException e) {
            e.getMessage();
        }
    }
    
    public void disconnectedServer() {
        try {
            if(this.in != null) {
                this.in.close();
            }
            if(this.out != null) {
                this.out.close();
            }
            if(this.socket != null) {
               this.socket.close();
            }
        } catch(IOException e) {
            e.getMessage();
        }
        System.exit(0);
    }
    
    public void sendMessage(String text) {
        try {
            out.writeObject(text);
            out.flush();
        }
        catch(IOException e) {
            e.getMessage();
        }
    }
    
    public void messageReceived(Message mess) {
        System.out.println(mess);
    }
}
