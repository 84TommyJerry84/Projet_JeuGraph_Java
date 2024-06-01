package Graph;

import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.ui.swingViewer.DefaultView;
import org.graphstream.ui.view.Viewer;
import org.graphstream.ui.view.ViewerPipe;
import org.graphstream.ui.view.ViewerListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 * Essaie de classe pour l'intégration dans l'interface Swing d'un Graph dont 
 * la création est inspiré de la classe GraphInteractif. (Non-concluant)
 */

public class GraphPanel extends JPanel implements ViewerListener {
    private boolean loop = true;
    private Graph graph;
    private ViewerPipe fromViewer;
    private DefaultView view;

    public GraphPanel(String level) {
        setLayout(new BorderLayout());
        run(level);
    }

    public void run(String level) {
        graph = Repertoire.createGraph(level);

        for (Node node : graph.getEachNode()) {
            node.addAttribute("ui.label", node.getId());
        }

        Viewer viewer = new Viewer(graph, Viewer.ThreadingModel.GRAPH_IN_GUI_THREAD);
        view = (DefaultView) viewer.addDefaultView(false); // The graph view component
        viewer.disableAutoLayout();
        fromViewer = viewer.newViewerPipe();
        fromViewer.addViewerListener(this);
        fromViewer.addSink(graph);

        add(view, BorderLayout.CENTER);

        new Thread(() -> {
            while (loop) {
                fromViewer.pump();
                try {
                    Thread.sleep(100);  // Add a delay to prevent the loop from running too fast
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                view.getCamera().resetView();
            }
        });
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
