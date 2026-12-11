package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener{

    String name;
    JButton start, back;
    
    Rules(String name) {
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Welcome " + name + " to Simple Minds");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);
        
        JLabel rules = new JLabel();
        rules.setBounds(20, 70, 740, 430);
        rules.setVerticalAlignment(SwingConstants.TOP);
        rules.setFont(new Font("Tahoma", Font.PLAIN, 15));
        rules.setText(
            "<html>" +
                "1. The quiz contains 10 multiple-choice questions on Java programming." + "<br><br>" +
                "2. Each question carries 10 marks. The maximum score is 100." + "<br><br>" +
                "3. You have 15 seconds to answer each question. The quiz moves to the next question when the time runs out." + "<br><br>" +
                "4. Select one option for each question and click Next to continue." + "<br><br>" +
                "5. There is no negative marking for wrong or unanswered questions." + "<br><br>" +
                "6. You may use the 50-50 Lifeline once. It removes two incorrect options." + "<br><br>" +
                "7. Click Submit after the last question to see your final score." + "<br><br>" +
                "8. Do not close the window during the quiz. Your progress will be lost." + "<br><br>" +
                "9. Answer honestly and without external help." + "<br><br>" +
                "10. Read each question carefully. Good luck!" +
            "</html>"
        );
        add(rules);
        
        back = new JButton("Back");
        back.setBounds(250, 520, 100, 30);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        start = new JButton("Start");
        start.setBounds(400, 520, 100, 30);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);
        
        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }
    
    public static void main(String[] args) {
        new Rules("User");
    }
}
