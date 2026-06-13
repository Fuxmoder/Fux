package Fux;
import java.awt.*;
import java.awt.event.*;

public class BaseFrame extends Frame {
    
    public BaseFrame() {
        class ClosingBeobachter extends WindowAdapter {
            @Override
            public void windowClosing(WindowEvent e) {
            try {
                Main.endProgramm();
            } catch (MotQException | LernenException e1) {
                e1.printStackTrace();
            }
            }}
            
            GridBagLayout layout = new GridBagLayout();
            GridBagConstraints gbc = new GridBagConstraints();
            setLayout(layout);
            addWindowListener( new ClosingBeobachter());
            setLocation(100, 100);
            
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
            
            Label Willkommen = new Label("Willkommen im Fuxprogramm!");
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.gridwidth = 3;
            gbc.fill = GridBagConstraints.BOTH;
            gbc.anchor = GridBagConstraints.CENTER;
            layout.setConstraints(Willkommen, gbc);
            add(Willkommen);
            
            Button MotQStart = new Button("Motivation!");
            MotQStart.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new MotQStartFrame();
                }
            });
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.BOTH;
            layout.setConstraints(MotQStart, gbc);
            add(MotQStart);
            
            Button Online = new Button("Online");
            Online.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("INOP");
                }
            });
            gbc.gridx = 1;
            gbc.gridy = 1;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.BOTH;
            layout.setConstraints(Online, gbc);
            add(Online);
            
            Button exitButton = new Button("Programm beenden");
            exitButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                            Main.endProgramm();
                        } catch (MotQException | LernenException e1) {
                            e1.printStackTrace();
                        }
                }
            });
            gbc.gridx = 2;
            gbc.gridy = 1;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.BOTH;
            gbc.anchor = GridBagConstraints.WEST;
            layout.setConstraints(exitButton, gbc);
            add(exitButton);
            
            Button lernenButton = new Button("Lernen");
            lernenButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new LernenWindow();
                }
            });
            gbc = makeGbc(0,2,1,1);
            gbc.fill = GridBagConstraints.BOTH;
            layout.setConstraints(lernenButton, gbc);
            add(lernenButton);
            
            Button PunishButton = new Button("Punish");
            PunishButton.addActionListener(new ActionListener () {
                @Override
                public void actionPerformed(ActionEvent e) {
                    
                }
            });
            gbc = makeGbc(1,2,1,1);
            gbc.fill = GridBagConstraints.BOTH;
            layout.setConstraints(PunishButton, gbc);
            add(PunishButton);

            setVisible(true);
}
    
    public GridBagConstraints makeGbc(int a, int b, int c, int d) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = a;
        gbc.gridy = b;
        gbc.gridheight = c;
        gbc.gridwidth = d;
        return gbc;
    }
}