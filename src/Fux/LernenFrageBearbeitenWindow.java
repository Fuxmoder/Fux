package Fux;

import java.awt.*;
import java.awt.event.*;

public class LernenFrageBearbeitenWindow extends Frame {
    
    LernenFrageBearbeitenWindow(LernenObject o, int position) {
        
        class ClosingBeobachter extends WindowAdapter {
            @Override
            public void windowClosing(WindowEvent e) {
            dispose();
            }}
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        setLayout(layout);
        addWindowListener(new ClosingBeobachter());
        setLocation(400,400);
        
        TextField FrageTextField = new TextField(o.FragenList[position]);
        FrageTextField.setEditable(true);
        gbc = makeGbc(0,0,1,1);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(FrageTextField, gbc);
        FrageTextField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                o.FragenList[position] = ((TextField) e.getSource()).getText();
            }
        });
        add(FrageTextField);

        
        TextField AntwortTextField = new TextField(o.AntwortenList[position]);
        AntwortTextField.setEditable(true);
        gbc = makeGbc(0,1,1,1);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(AntwortTextField, gbc);
        AntwortTextField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                o.AntwortenList[position] = ((TextField) e.getSource()).getText();
            }
        });
        add(AntwortTextField);
        
        Button FertigButton = new Button("Fertig");
        FertigButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        gbc = makeGbc(0,2,1,1);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(FertigButton, gbc);
        add(FertigButton);
        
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
