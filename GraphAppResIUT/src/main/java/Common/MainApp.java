/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Common;

import Client.Client;
import Server.Server;

/**
 *
 * @author p2004098
 */
public class MainApp {
    
    public static void main(String[] args) {
        if (args.length == 0 || args.length > 2) {
            printUsage();
        } else {
            Integer port = Integer.valueOf(args[0]);
            if(args.length == 1) {
                Server s = new Server(port);
            } else {
                String address = args[1];
                Client c = new Client(address, port);
            }
            
       }
    }
    private static void printUsage() {
        System.out.println("java Common.MainApp <port> <address>");
        System.out.println("\t<port>: server's port");
        System.out.println("java Common.MainApp <port> <address>");
        System.out.println("\t<address>: server's ip address");
        System.out.println("\t<port>: server's port");
    }
}
