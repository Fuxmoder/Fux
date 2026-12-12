package Lernen;
import java.awt.*;
import java.awt.event.*;
import java.util.ListIterator;

import Fux.*;

public class LernenWindow extends Frame {
    
    private List list;
    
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
        
        CustomItemListener listItemListener = new CustomItemListener();
        list = new List(20, false);
        ListIterator<String> lernenTitleListIterator = Main.lernenTitleList.listIterator();
        while (lernenTitleListIterator.hasNext()) {
            list.add(lernenTitleListIterator.next());
        }
        list.addItemListener(listItemListener);
        gbc = makeGbc(0,0,1,4);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(list, gbc);
        add(list);
        
        Button oeffnenButton = new Button("Öffnen");
        oeffnenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int auswahl = listItemListener.selecteditem;
                String auswahlString = Main.lernenTitleList.get(auswahl);
                new LernenRunningWindow(LernenWindow.this,  auswahlString);
                System.out.printf(auswahlString + "geöffnet");
            }
        });
        gbc = makeGbc(0,1,1,1);
        layout.setConstraints(oeffnenButton, gbc);
        add(oeffnenButton);
        
        Button erstellenButton = new Button("Erstellen");
        erstellenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new LernenErstellenWindow(LernenWindow.this);
            }
        });        
        gbc = makeGbc(1,1,1,1);
        layout.setConstraints(erstellenButton, gbc);
        add(erstellenButton);
        
        Button zurueckButton = new Button("Zurück");
        oeffnenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        gbc = makeGbc(2,1,1,1);
        layout.setConstraints(zurueckButton, gbc);
        add(zurueckButton);
        
        Button bearbeitenButton = new Button("bearbeiten");
        bearbeitenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               int auswahl = listItemListener.selecteditem;
               String auswahlString = Main.lernenTitleList.get(auswahl);
               new LernenBearbeitenWindow(LernenWindow.this, auswahlString);
            }
        });
        gbc = makeGbc(3,1,1,1);
        layout.setConstraints(bearbeitenButton, gbc);
        add(bearbeitenButton);
        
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
    
    public void repaintList() {
        this.list.removeAll();
        ListIterator<String> lernenTitleListIterator = Main.lernenTitleList.listIterator();
        while (lernenTitleListIterator.hasNext()) {
            list.add(lernenTitleListIterator.next());
        }
        this.list.repaint();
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
