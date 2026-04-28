package Fux;
import java.awt.*;
import java.awt.event.*;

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
        for (int i = 0; i < Main.lernenList.nextFreeIndex; i++) {
            list.add(Main.lernenList.getObject(i).titel);
        }
        
        
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(list, gbc);
        add(list);
        
        Button oeffnenButton = new Button("Öffnen");
        oeffnenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int auswahl = listItemListener.selecteditem;
                new LernenRunningWindow(LernenWindow.this,  Main.lernenList.getObject(auswahl));
            }
        });
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(oeffnenButton, gbc);
        add(oeffnenButton);
        
        Button erstellenButton = new Button("Erstellen");
        erstellenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new LernenErstellenWindow(LernenWindow.this);
            }
        });
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(erstellenButton, gbc);
        add(erstellenButton);
        
        Button bearbeitenButton = new Button("bearbeiten");
        bearbeitenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               int auswahl = listItemListener.selecteditem;
               new LernenBearbeitenWindow(LernenWindow.this, Main.lernenList.getObject(auswahl));
            }
        });
        
        Button zurueckButton = new Button("Zurück");
        oeffnenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(zurueckButton, gbc);
        add(zurueckButton);
        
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
        for (int i = 0; i < Main.lernenList.nextFreeIndex; i++) {
            this.list.add(Main.lernenList.getObject(i).titel);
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
