package Graph;

import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.Edge;
import org.graphstream.ui.view.Viewer;
import org.graphstream.ui.view.ViewerPipe;
import org.graphstream.ui.view.ViewerListener;

public class GraphInteractif implements ViewerListener{
    private boolean loop = true;
    private Graph graph;

    public static void main(String[] args) {
        
        new GraphInteractif().run("7");
    }

    public void run(String i) {
        graph = Repertoire.createGraph(i);
        
        for (Node node : graph.getEachNode()) {
            node.addAttribute("ui.label", node.getId());
        }
        
        // Inutile si arêtes inutilisées
        /*
        for (Edge edge : graph.getEachEdge()) {
            edge.addAttribute("ui.label", edge.getId());
        }
        */
        
        Viewer viewer = graph.display();
        viewer.disableAutoLayout();
        ViewerPipe fromViewer = viewer.newViewerPipe();
        fromViewer.addViewerListener(this);
        fromViewer.addSink(graph);

        while (loop) {
            fromViewer.pump();
            try {
                Thread.sleep(100);  // Ajoutez un délai pour éviter une boucle trop rapide
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void viewClosed(String id) {
        loop = false;
    }

    @Override
    public void buttonPushed(String id) {
        System.out.println("Node or edge clicked: " + id);
        Node node = graph.getNode(id);
        if (node != null) {
            node.addAttribute("ui.style", "fill-color: red;");
        }
    }

    @Override
    public void buttonReleased(String id) {
        // Do nothing
    }
}

