import java.applet.Applet;
import java.awt.*;

/* 
<applet code="LayoutDemo" width=300 height=300>
</applet>
*/

public class LayoutDemo extends Applet {
    public void init() {
        setLayout(new GridLayout(3, 1)); // main layout: 3 rows

        // -------- Panel with BorderLayout --------
        Panel borderPanel = new Panel();
        borderPanel.setLayout(new BorderLayout());
        borderPanel.add(new Button("north"), BorderLayout.NORTH);
        borderPanel.add(new Button("south"), BorderLayout.SOUTH);
        borderPanel.add(new Button("east"), BorderLayout.EAST);
        borderPanel.add(new Button("west"), BorderLayout.WEST);
        borderPanel.add(new Button("center"), BorderLayout.CENTER);
        borderPanel.setBackground(Color.lightGray);
        add(borderPanel);

        // -------- Panel with FlowLayout --------
        Panel flowPanel = new Panel();
        flowPanel.setLayout(new FlowLayout());
        flowPanel.setBackground(Color.red);
        flowPanel.add(new Checkbox("First"));
        flowPanel.add(new Checkbox("Second"));
        flowPanel.add(new Checkbox("Third"));
        add(flowPanel);

        // -------- Panel with GridLayout --------
        Panel gridPanel = new Panel();
        gridPanel.setLayout(new GridLayout(2, 2));
        gridPanel.add(new Button("First"));
        gridPanel.add(new Button("Second"));
        gridPanel.add(new Button("Third"));
        gridPanel.add(new Button("Fourth"));
        add(gridPanel);
    }
}
