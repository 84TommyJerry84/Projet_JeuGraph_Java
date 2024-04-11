/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testuse;

import org.jgrapht.*;
import org.jgrapht.graph.*;
/*
import org.jgrapht.nio.*;
import org.jgrapht.nio.dot.*;
*/
import org.jgrapht.traverse.*;

import java.io.*;
import java.net.*;
import java.util.*;

/**
 *
 * @author p1804631
 */
public class demo1 {
    public static void main(String[] args) throws URISyntaxException {
        Graph<URI, DefaultEdge> g = new DefaultDirectedGraph<>(DefaultEdge.class);

        URI google = new URI("http://www.google.com");
        URI wikipedia = new URI("http://www.wikipedia.org");
        URI jgrapht = new URI("http://www.jgrapht.org");

        // add the vertices
        g.addVertex(google);
        g.addVertex(wikipedia);
        g.addVertex(jgrapht);

        // add edges to create linking structure
        g.addEdge(jgrapht, wikipedia);
        g.addEdge(google, jgrapht);
        g.addEdge(google, wikipedia);
        g.addEdge(wikipedia, google);
        
        
        //
        System.out.println(g.toString());
    }
}
