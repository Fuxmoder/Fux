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
        setLocation(350,350);
        
        Button neueFrageButton = new Button("Neue Frage Hinzufügen");
        neueFrageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               dispose();
            }
        });
        
        CustomItemListener listItemListener = new CustomItemListener();
        
        List list = new List(30, false);
        
        list.addItemListener(listItemListener);
        add(list);
        
        
        setVisible(true);
    }
}
