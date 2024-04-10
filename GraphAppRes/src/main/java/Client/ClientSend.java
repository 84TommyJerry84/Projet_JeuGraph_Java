/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Client;

import Common.Message;
import java.net.Socket;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.Scanner;


/**
 *
 *  A REMPLACER PAR LE CONTROLLEUR DE L'INTERFACE GRAPH
 * 
 * @author User
 */
public class ClientSend implements Runnable {
    
    private ObjectOutputStream out;
    private Socket socket;
    
    public ClientSend(ObjectOutputStream out, Socket socket) {
        this.out = out;
        this.socket = socket;
    }
    
    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Votre message >> ");
            String m = sc.nextLine();
            Message mess = new Message("client", m);
            if(m.toLowerCase().equals("exit")) {
                System.exit(0);
            }
            try {
                out.writeObject(mess);
                out.flush();
            }
            catch(IOException e) {
                e.getMessage();
            }
        }
    }
    
}
