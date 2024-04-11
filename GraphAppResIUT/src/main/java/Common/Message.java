/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Common;

import java.io.Serializable;

/**
 *
 * @author User
 */
public class Message implements Serializable{
    
    private String sender;
    private String content;
    
    public Message(String s, String c) {
        this.sender = s;
        this.content = c;
    }
    
    public void setSender(String s) {
        this.sender = s;
    }

    @Override
    public String toString() {
        return "\n" + this.sender + ": " + this.content;
    }
}
