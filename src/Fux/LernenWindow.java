package Fux;
import java.awt.*;
import java.awt.event.*;

public class LernenWindow extends Frame {
    
    public LernenWindow() {
        class closingBeobachter extends WindowAdapter{
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        }

        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        setLayout(layout);
        addWindowListener(new closingBeobachter());
        setLocation(250, 250);
        
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension d = getSize();
                Dimension minD = getMinimumSize();
                if (d.width < minD.width) {
                    d.width = minD.width;
                }
                if (d.height < minD.height) {
                    d.height = minD.height;
                }
                setSize(d);
            }
        });
        
        
        
        
        
        
        setVisible(true);
    }
}
