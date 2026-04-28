package Fux;

import java.awt.*;
import java.awt.event.*;

public class LernenBearbeitenWindow extends Dialog{

    public LernenBearbeitenWindow(Frame owner, LernenObject o) {
        super(owner);
        class ClosingBeobachter extends WindowAdapter {
            @Override
            public void windowClosing(WindowEvent e) {
            dispose();
            }}
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        setLayout(layout);
        addWindowListener(new ClosingBeobachter());
        setLocation(350,350);
        
        
        
        Button neueFrageButton = new Button("Neue Frage Hinzufügen");
        neueFrageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               dispose();
            }
        });
        
        layout.setConstraints(neueFrageButton, makeGbc(0,0,1,1));
        add(neueFrageButton);
        
        CustomItemListener listItemListener = new CustomItemListener();
        
        List list = new List(30, false);
        
        list.addItemListener(listItemListener);
        layout.setConstraints(list, makeGbc(0,1,3,3));
        add(list);
        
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
    
    public GridBagConstraints makeGbc(int a, int b, int c, int d) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = a;
        gbc.gridy = b;
        gbc.gridheight = c;
        gbc.gridwidth = d;
        gbc.fill =GridBagConstraints.NONE;
        return gbc;
    }
    
}
