package Graph;

import org.graphstream.graph.Graph;
import org.graphstream.graph.implementations.SingleGraph;

public class Repertoire {
    
    public static Graph createGraph(String i) {
        
        Graph graph = new SingleGraph("Graph");
        
        switch(i) {
            case "1":
                graph.addNode("A").setAttribute("xy", 0, 0);
                graph.addNode("B").setAttribute("xy", 1.5, 1.5);
                graph.addNode("C").setAttribute("xy", 3, 0);
                graph.addNode("D").setAttribute("xy", 1.5, -1.5);
                graph.addNode("E").setAttribute("xy", -1.5, -1.5);
                graph.addNode("F").setAttribute("xy", -3, 0);

                graph.addEdge("AB", "A", "B");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("AD", "A", "D");
                graph.addEdge("AE", "A", "E");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                break;
                
            case "2":
                graph.addNode("A").setAttribute("xy", 0, 0);
                graph.addNode("B").setAttribute("xy", 1.5, 1.5);
                graph.addNode("C").setAttribute("xy", 3, 0);
                graph.addNode("D").setAttribute("xy", 1.5, -1.5);
                graph.addNode("E").setAttribute("xy", -1.5, -1.5);
                graph.addNode("F").setAttribute("xy", -3, 0);

                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FA", "F", "A");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("CE", "C", "E");
                graph.addEdge("EA", "E", "A");
                break; 
                
            case "3":
                graph.addNode("A").setAttribute("xy", -0.5, 1);
                graph.addNode("B").setAttribute("xy", 1.5, 2);
                graph.addNode("C").setAttribute("xy", 3, 0);
                graph.addNode("D").setAttribute("xy", 2, -1.5);
                graph.addNode("E").setAttribute("xy", -1, -2);
                graph.addNode("F").setAttribute("xy", -3, 0);
                graph.addNode("G").setAttribute("xy", -1.5, 1.5);

                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FG", "F", "G");
                graph.addEdge("GA", "G", "A");
                graph.addEdge("AD", "A", "D");
                graph.addEdge("BE", "B", "E");
                graph.addEdge("CF", "C", "F");
                break;
                
            case "4":
                graph.addNode("A").setAttribute("xy", 2, 1.5);
                graph.addNode("B").setAttribute("xy", 0.5, 0);
                graph.addNode("C").setAttribute("xy", 4, 0);
                graph.addNode("D").setAttribute("xy", 2, -1);
                graph.addNode("E").setAttribute("xy", 1, -3);
                graph.addNode("F").setAttribute("xy", -0.5, -1);
                graph.addNode("G").setAttribute("xy", -3, 0);
                graph.addNode("H").setAttribute("xy", -0.5, 1.5);

                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FG", "F", "G");
                graph.addEdge("GH", "G", "H");
                graph.addEdge("HA", "H", "A");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("BD", "B", "D");
                graph.addEdge("CE", "C", "E");
                graph.addEdge("DF", "D", "F");
                graph.addEdge("EG", "E", "G");
                graph.addEdge("FH", "F", "H");
                break;
                
            case "5":
                graph.addNode("A").setAttribute("xy", 0, 0);
                graph.addNode("B").setAttribute("xy", 2, 1);
                graph.addNode("C").setAttribute("xy", 4, 0);
                graph.addNode("D").setAttribute("xy", 3, -2);
                graph.addNode("E").setAttribute("xy", 1, -3);
                graph.addNode("F").setAttribute("xy", -1, -2);
                graph.addNode("G").setAttribute("xy", -2, 0);
                graph.addNode("H").setAttribute("xy", -1, 2);
                graph.addNode("I").setAttribute("xy", 1, 3);    

                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FG", "F", "G");
                graph.addEdge("GH", "G", "H");
                graph.addEdge("HI", "H", "I");
                graph.addEdge("IA", "I", "A");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("BD", "B", "D");
                graph.addEdge("CE", "C", "E");
                graph.addEdge("DF", "D", "F");
                graph.addEdge("EG", "E", "G");
                graph.addEdge("FH", "F", "H");
                graph.addEdge("GI", "G", "I");
                break;
                
            case "6":
                graph.addNode("A").setAttribute("xy", 0, 0);
                graph.addNode("B").setAttribute("xy", 2, 1);
                graph.addNode("C").setAttribute("xy", 4, 0);
                graph.addNode("D").setAttribute("xy", 3, -2);
                graph.addNode("E").setAttribute("xy", 1, -3);
                graph.addNode("F").setAttribute("xy", -1, -2);
                graph.addNode("G").setAttribute("xy", -2, 0);
                graph.addNode("H").setAttribute("xy", -1, 2);
                graph.addNode("I").setAttribute("xy", 1, 3);
                graph.addNode("J").setAttribute("xy", 3, 3);
                graph.addNode("K").setAttribute("xy", 5, 2);
                graph.addNode("L").setAttribute("xy", 6, 0);
                graph.addNode("M").setAttribute("xy", 5, -2);
                graph.addNode("N").setAttribute("xy", 3, -4);
                graph.addNode("O").setAttribute("xy", 1, -5);
                graph.addNode("P").setAttribute("xy", -1, -4);
                
                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FG", "F", "G");
                graph.addEdge("GH", "G", "H");
                graph.addEdge("HI", "H", "I");
                graph.addEdge("IA", "I", "A");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("BD", "B", "D");
                graph.addEdge("CE", "C", "E");
                graph.addEdge("DF", "D", "F");
                graph.addEdge("EG", "E", "G");
                graph.addEdge("FH", "F", "H");
                graph.addEdge("GI", "G", "I");
                graph.addEdge("IJ", "I", "J");
                graph.addEdge("JK", "J", "K");
                graph.addEdge("KL", "K", "L");
                graph.addEdge("LM", "L", "M");
                graph.addEdge("MN", "M", "N");
                graph.addEdge("NO", "N", "O");
                graph.addEdge("OP", "O", "P");
                graph.addEdge("PA", "P", "A");
                break;
                
            case "7":
                graph.addNode("A").setAttribute("xy", 0, 0);
                graph.addNode("B").setAttribute("xy", 2, 1);
                graph.addNode("C").setAttribute("xy", 4, 0);
                graph.addNode("D").setAttribute("xy", 3, -2);
                graph.addNode("E").setAttribute("xy", 1, -3);
                graph.addNode("F").setAttribute("xy", -1, -2);
                graph.addNode("G").setAttribute("xy", -2, 0);
                graph.addNode("H").setAttribute("xy", -1, 2);
                graph.addNode("I").setAttribute("xy", 1, 3);
                graph.addNode("J").setAttribute("xy", 3, 3);
                graph.addNode("K").setAttribute("xy", 5, 2);
                graph.addNode("L").setAttribute("xy", 6, 0);
                graph.addNode("M").setAttribute("xy", 5, -2);
                graph.addNode("N").setAttribute("xy", 3, -4);
                graph.addNode("O").setAttribute("xy", 1, -5);
                graph.addNode("P").setAttribute("xy", -1, -4);
                graph.addNode("Q").setAttribute("xy", -3, -3);
                graph.addNode("R").setAttribute("xy", -4, -1);
                graph.addNode("S").setAttribute("xy", -3, 1);
                graph.addNode("T").setAttribute("xy", -2, 3);

                graph.addEdge("AB", "A", "B");
                graph.addEdge("BC", "B", "C");
                graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EF", "E", "F");
                graph.addEdge("FG", "F", "G");
                graph.addEdge("GH", "G", "H");
                graph.addEdge("HI", "H", "I");
                graph.addEdge("IA", "I", "A");
                graph.addEdge("AC", "A", "C");
                graph.addEdge("BD", "B", "D");
                graph.addEdge("CE", "C", "E");
                graph.addEdge("DF", "D", "F");
                graph.addEdge("EG", "E", "G");
                graph.addEdge("FH", "F", "H");
                graph.addEdge("GI", "G", "I");
                graph.addEdge("IJ", "I", "J");
                graph.addEdge("JK", "J", "K");
                graph.addEdge("KL", "K", "L");
                graph.addEdge("LM", "L", "M");
                graph.addEdge("MN", "M", "N");
                graph.addEdge("NO", "N", "O");
                graph.addEdge("OP", "O", "P");
                graph.addEdge("PQ", "P", "Q");
                graph.addEdge("QR", "Q", "R");
                graph.addEdge("RS", "R", "S");
                graph.addEdge("ST", "S", "T");
                graph.addEdge("TA", "T", "A");
                break;
            
            default:
                System.out.println("Aucun graphe correspondant");
                System.exit(0);
        }
        
        defineStyle(graph);

        return graph;
    }
    
    public static void defineStyle(Graph graph) {
        String styleSheet =
            "node {" +
            "   fill-color: black;" +
            "   size: 20px;" +
            "   text-size: 14px;" +
            "   text-alignment: under;" +
            "}" +
            "edge {" +
            "   fill-color: grey;" +
            "   size: 5px;" + 
            "   text-size: 14px;" +
            "}";

        graph.setAttribute("ui.stylesheet", styleSheet);
        graph.setAttribute("ui.quality");
        graph.setAttribute("ui.antialias");
    }
}
