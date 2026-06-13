package Fux;

import java.awt.*;
import java.awt.event.*;

public class LernenNeueFrageWindow extends Dialog {
    
    private String eingabeFrage;
    private String eingabeAntwort;
    private LernenBearbeitenWindow LastWindow;

    public LernenNeueFrageWindow(Dialog owner, LernenObject o) {
        super(owner);
        LastWindow = (LernenBearbeitenWindow) owner;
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
        
        Label überschrift = new Label("Bitte Frage eingeben!");
        gbc = makeGbc(0,0,1,1);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(überschrift, gbc);
        add(überschrift);
        
        TextField FrageTextField = new TextField(50);
        FrageTextField.setEditable(true);
        FrageTextField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eingabeFrage = ((TextField) e.getSource()).getText();
            }
        });
        layout.setConstraints(FrageTextField, makeGbc(0,1,1,1));
        add(FrageTextField);
        
        Button WeiterButton = new Button("Weiter");
        WeiterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AntwortWindow(LernenNeueFrageWindow.this, o, LastWindow);
            }
        });
        
        layout.setConstraints(WeiterButton, makeGbc(0,2,1,1));
        add(WeiterButton);
        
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
    
    private void saveEntry (String frage, String antwort, LernenObject o) {
        o.FragenList[o.nextFreeIndex] = frage;
        o.AntwortenList[o.nextFreeIndex] =antwort;
        o.nextFreeIndex++;
    }
    
     class AntwortWindow extends Dialog {
         public AntwortWindow(Dialog owner, LernenObject o, LernenBearbeitenWindow LastWindow) {
         super(owner);
                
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
                setLocation(500, 500);
                
                Label überschrift = new Label("Bitte antwort eingeben!");
                gbc = makeGbc(0,0,1,1);
                gbc.fill =GridBagConstraints.BOTH;
                layout.setConstraints(überschrift, gbc);
                add(überschrift);
                
                TextField AntwortTextField = new TextField(50);
                AntwortTextField.setEditable(true);
                AntwortTextField.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        eingabeAntwort = ((TextField) e.getSource()).getText();
                    }
                });
                layout.setConstraints(AntwortTextField, makeGbc(0,1,1,5));
                add(AntwortTextField);
                
                Button FertigButton = new Button("Fertig");
                FertigButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        
                        System.out.println(eingabeFrage);
                        System.out.println(eingabeAntwort);
                        saveEntry(eingabeFrage, eingabeAntwort, o);
                        dispose();
                        owner.dispose();
                        LastWindow.dispose();
                        new LernenBearbeitenWindow((Frame) LastWindow.getOwner(), o);
                    }
                });
                layout.setConstraints(FertigButton, makeGbc(0,2,1,1));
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
            
        };
    }