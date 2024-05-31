package Graph;

import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.ui.swingViewer.ViewPanel;
import org.graphstream.ui.view.Viewer;
import org.graphstream.ui.view.ViewerPipe;
import org.graphstream.ui.view.ViewerListener;

import javax.swing.*;
import java.awt.*;

public class GraphSwingApp extends JFrame implements ViewerListener {
    private boolean loop = true;
    private Graph graph;

    public GraphSwingApp(String i) {
        // Configure the JFrame
        setTitle("GraphStream Swing Application");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create the graph
        graph = Repertoire.createGraph(i);

        for (Node node : graph.getEachNode()) {
            node.addAttribute("ui.label", node.getId());
        }

        // Display the graph in a Swing-compatible view
        Viewer viewer = new Viewer(graph, Viewer.ThreadingModel.GRAPH_IN_ANOTHER_THREAD);
        viewer.disableAutoLayout();
        ViewPanel viewPanel = viewer.addDefaultView(false); // false indicates "no JFrame."

        // Create a panel for the button and chat area
        JPanel topRightPanel = new JPanel();
        topRightPanel.setLayout(new BorderLayout());
        
        JButton optionButton = new JButton("Option");
        JPanel chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBorder(BorderFactory.createTitledBorder("Chat"));
        chatPanel.setPreferredSize(new Dimension(200, 0));  // Set a preferred width

        // Adding the button and chat panel to the top right panel
        topRightPanel.add(optionButton, BorderLayout.NORTH);
        topRightPanel.add(chatPanel, BorderLayout.CENTER);

        // Adding components to the main frame
        add(viewPanel, BorderLayout.CENTER);
        add(topRightPanel, BorderLayout.EAST);

        // Set up the ViewerPipe for interactive events
        ViewerPipe fromViewer = viewer.newViewerPipe();
        fromViewer.addViewerListener(this);
        fromViewer.addSink(graph);

        // Start a separate thread to handle events
        new Thread(() -> {
            while (loop) {
                fromViewer.pump();
                try {
                    Thread.sleep(100);  // Add a delay to avoid a tight loop
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        // Make the frame visible
        setVisible(true);
    }

    @Override
    public void viewClosed(String id) {
        loop = false;
        dispose(); // Close the JFrame when the view is closed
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GraphSwingApp("5"));
    }
}
