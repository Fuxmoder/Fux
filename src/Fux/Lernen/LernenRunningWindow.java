package Lernen;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

import Fux.Main;

public class LernenRunningWindow extends Frame {
    
    LernenObjectDB lernenObject;
    
    public LernenRunningWindow(Frame owner, String auswahlString) {
        super();
        System.out.printf("Fenster geöffnet" + auswahlString);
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
        setTitle(auswahlString);
        setSize(1000,500);

        try {
            lernenObject = Main.ldba.getQuestionsAndAnswersIntoDB(auswahlString);
        } catch (SQLException e1) {
            e1.printStackTrace();
        }
        
        //chooses random number to choose random question between the first and last question
        int randomNumber = (int) (Math.random() * (lernenObject.nextFreeIndex - 1));
        System.out.println(randomNumber);
        String question = lernenObject.FragenList[randomNumber].frage;
        int questionvalue = lernenObject.FragenList[randomNumber].wert;
        String answer = lernenObject.AntwortenList[randomNumber].antwort;
        int answerValue = lernenObject.AntwortenList[randomNumber].wert;
        TextArea questionLabel = new TextArea(question, 2, 100, 3);
        questionLabel.setEditable(false);
        gbc = makeGbc(0,0,2,2);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(questionLabel, gbc);
        add(questionLabel);
        TextArea answerField = new TextArea(5, 100);
        gbc = makeGbc(0,2,2,2);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(answerField, gbc);
        add(answerField);
        
        TextArea answerLabel = new TextArea(answer, 10, 100, 3);
        answerLabel.setEditable(false);
        answerLabel.setColumns(50);
        gbc = makeGbc(0,5,2,2);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(answerLabel, gbc);
        
        Button correctButton = new Button("correct");
        correctButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lernenObject.AntwortenList[randomNumber].richtig();
                dispose();
                LernenRunningWindow.this.dispose();
                new LernenRunningWindow(owner, auswahlString, lernenObject);
            }
        });
        gbc =makeGbc(0,7,1,1);
        gbc.weightx = 0.5;
        layout.setConstraints(correctButton, gbc);
        
        Button wrongButton = new Button("wrong");
        wrongButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                LernenRunningWindow.this.dispose();
                new LernenRunningWindow(owner, auswahlString, lernenObject);
            }
        });
        gbc = makeGbc(1,7,1,1);
        gbc.fill =GridBagConstraints.BOTH;
        gbc.weightx = 0.5;
        layout.setConstraints(wrongButton, gbc);
        
        Button checkButton = new Button("check answer");
        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                add(answerLabel);
                add(correctButton);
                add(wrongButton);
                invalidate();
                validate();
                repaint();
            }
        });
        gbc = makeGbc(0,4,1,2);
        gbc.fill =GridBagConstraints.BOTH;
        gbc.weightx = 1;
        layout.setConstraints(checkButton, gbc);
        add(checkButton);
        setVisible(true);
        //set cursor to answerField when Window becomes Visible
        answerField.requestFocusInWindow();
    }
    
    public LernenRunningWindow(Frame owner, String auswahlString, LernenObjectDB lernenObject) {
        super();
        System.out.println("Fenster geöffnet");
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
        setTitle(auswahlString);
        setSize(1000,500);
        
        //chooses random number to choose random question between the first and last question
        int randomNumber = (int) (Math.random() * (lernenObject.nextFreeIndex - 1));
        System.out.println(randomNumber);
        String question = lernenObject.FragenList[randomNumber].frage;
        int questionvalue = lernenObject.FragenList[randomNumber].wert;
        String answer = lernenObject.AntwortenList[randomNumber].antwort;
        int answerValue = lernenObject.AntwortenList[randomNumber].wert;
        TextArea questionLabel = new TextArea(question, 2, 100, 3);
        questionLabel.setEditable(false);
        gbc = makeGbc(0,0,2,2);
        gbc.fill = GridBagConstraints.BOTH;
        layout.setConstraints(questionLabel, gbc);
        add(questionLabel);
        TextArea answerField = new TextArea(5, 100);
        gbc = makeGbc(0,2,2,2);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(answerField, gbc);
        add(answerField);
        
        TextArea answerLabel = new TextArea(answer, 10, 100, 3);
        answerLabel.setEditable(false);
        answerLabel.setColumns(50);
        gbc = makeGbc(0,5,2,2);
        gbc.fill =GridBagConstraints.BOTH;
        layout.setConstraints(answerLabel, gbc);
        
        Button correctButton = new Button("correct");
        correctButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lernenObject.AntwortenList[randomNumber].richtig();
                dispose();
                LernenRunningWindow.this.dispose();
                new LernenRunningWindow(owner, auswahlString, lernenObject);
            }
        });
        gbc =makeGbc(0,7,1,1);
        gbc.weightx = 0.5;
        layout.setConstraints(correctButton, gbc);
        
        Button wrongButton = new Button("wrong");
        wrongButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                LernenRunningWindow.this.dispose();
                new LernenRunningWindow(owner, auswahlString, lernenObject);
            }
        });
        gbc = makeGbc(1,7,1,1);
        gbc.fill =GridBagConstraints.BOTH;
        gbc.weightx = 0.5;
        layout.setConstraints(wrongButton, gbc);
        
        Button checkButton = new Button("check answer");
        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                add(answerLabel);
                add(correctButton);
                add(wrongButton);
                invalidate();
                validate();
                repaint();
            }
        });
        gbc = makeGbc(0,4,1,2);
        gbc.fill =GridBagConstraints.BOTH;
        gbc.weightx = 1;
        layout.setConstraints(checkButton, gbc);
        add(checkButton);
        setVisible(true);
        //set cursor to answerField when Window becomes Visible
        answerField.requestFocusInWindow();
    }
    
    public GridBagConstraints makeGbc(int a, int b, int c, int d) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = a;
        gbc.gridy = b;
        gbc.gridheight = c;
        gbc.gridwidth = d;
        gbc.fill =GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        gbc.weightx = 0;
        gbc.weighty = 0;
        return gbc;
    }
    
}
