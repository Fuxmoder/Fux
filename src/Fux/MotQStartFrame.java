package Fux;
import java.awt.*;
import java.awt.event.*;
import java.awt.GridBagConstraints;

public class MotQStartFrame extends Frame {

    public MotQStartFrame() {
        super("woof");
        class ClosingBeobachter extends WindowAdapter {
            @Override
            public void windowClosing(WindowEvent e) {
            dispose();
            }}
        
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints  gbc = new GridBagConstraints();
        setLayout(layout);
        addWindowListener(new ClosingBeobachter());
        setLocation(250,200);
        
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension d = MotQStartFrame.this.getSize();
                Dimension minD = MotQStartFrame.this.getMinimumSize();
                if (d.width < minD.width) {
                    d.width = minD.width;
                }
                if (d.height < minD.height) {
                    d.height = minD.height;
                }
                MotQStartFrame.this.setSize(d);
            }
        });
        
        Button addButton = new Button("Hinzufügen");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MotQAddFrame(MotQStartFrame.this);
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(addButton, gbc);
        add(addButton);
        
        CustomItemListener listItemListener = new CustomItemListener();
        
        Button deleteButton = new Button("Löschen");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int auswahl = listItemListener.selecteditem;
                Main.MotQList.DeleteFromList(auswahl);
                System.out.println(listItemListener.selectedEntry + " gelöscht");
            }
        });
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(deleteButton, gbc);
        add(deleteButton);
        
        
        Button closeWindow = new Button("Fenster Schliessen");
        closeWindow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }});
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(closeWindow, gbc);
        add(closeWindow);
        
        List list = new List(10, false);
        for (int i = 0; i < Main.MotQList.nextFreeIndex; i++) {
            list.add(Main.MotQList.ArrList[i].getEntry());
        }
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 2;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(list, gbc);
        
        list.addItemListener(listItemListener);
        add(list);
        
        setVisible(true);
    }
    
}
