package Fux;

import java.awt.*;
import java.awt.event.*;

public class LernenErstellenWindow extends Dialog {

    public LernenErstellenWindow(LernenWindow owner) {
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
        setLocation(300, 300);
        
        TextField titel = new TextField("Titel", 40);
        titel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String eingabe = ((TextField) e.getSource()).getText();
                LernenObject newLernenObject = new LernenObject(eingabe);
                int postionOfNewObject = Main.lernenList.AddToList(newLernenObject);
                owner.repaint();
                dispose();
                new LernenBearbeitenWindow(owner, Main.lernenList.getObject(postionOfNewObject));
                owner.repaintComponents();
            }
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(titel, gbc);
        add(titel);
        
        Button abbrechenButton = new Button("abbrechen");
        abbrechenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               dispose();
            }
        });
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        layout.setConstraints(abbrechenButton, gbc);
        add(abbrechenButton);
        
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
