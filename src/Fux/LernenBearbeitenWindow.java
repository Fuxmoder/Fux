package Fux;

import java.awt.*;
import java.awt.event.*;

public class LernenBearbeitenWindow extends Dialog{
    
    List list;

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
        CustomItemListener listItemListener = new CustomItemListener();
        
        Label titel = new Label(o.titel);
        gbc = makeGbc(0,0,1,1);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(titel, gbc);
        add(titel);
        
        
        
        Button neueFrageButton = new Button("Neue Frage Hinzufügen");
        neueFrageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new LernenNeueFrageWindow(LernenBearbeitenWindow.this, o);
            }
        });
        layout.setConstraints(neueFrageButton, makeGbc(0,1,1,1));
        add(neueFrageButton);
        
        Button FrageBearbeitenButton = new Button("Frage Bearbeiten");
        FrageBearbeitenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LernenFrageBearbeitenWindow(o, listItemListener.selecteditem);
            }
        });
        gbc = makeGbc(1,1,1,1);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(FrageBearbeitenButton, gbc);
        add(FrageBearbeitenButton);
        

        
        list = new List(30, false);
        for (int i = 0; i < o.nextFreeIndex ; i++) {
            list.add(o.FragenList[i]);
        }
        
        list.addItemListener(listItemListener);
        gbc = makeGbc(0,2,3,3);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(list, gbc);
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
