package Fux;
import java.awt.Dialog;
import java.awt.TextField;
import java.awt.*;
import java.awt.event.*;

public class MotQAddFrame extends Dialog {
    
    private TextField tf;
    protected String eingabe;
    
    
    public MotQAddFrame(Frame owner) {
        super(owner, true);
        tf = new TextField("",50);
        tf.setEditable(true);
        tf.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MotQAddFrame.this.eingabe = ((TextField) e.getSource()).getText();
            }
        });
        add(tf);
        setLayout(new FlowLayout());
        
        Button addButton = new Button("Hinzufügen");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed (ActionEvent e) {
                 Main.MotQList.AddToList(MotQAddFrame.this.eingabe);
                 dispose();
                 
            }
        });
        
        Button abortButton = new Button("Abbrechen");
        abortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        class ClosingBeobachter extends WindowAdapter {
            @Override
            public void windowClosing(WindowEvent e) {
            dispose();
            }}
        
        addWindowListener(new ClosingBeobachter());
        add(addButton);
        add(abortButton);
        setSize(400,200);
        setLocation(300,300);
        setVisible(true);
    }
}
