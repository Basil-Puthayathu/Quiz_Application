import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class mainMenu implements ActionListener {
    static String command;
    Color btnBackground = new Color(160, 21, 62);

    public mainMenu() {
        JFrame frame = new JFrame("Quiz");
        frame.setSize(1650, 1080);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(9, 13, 20));

        JLabel title = new JLabel("Java Quiz");
        title.setBounds(650, 340, 300, 50);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JButton arrayBtn = new JButton("Array");
        arrayBtn.setBounds(620, 380, 180, 50);
        arrayBtn.addActionListener(this);
        arrayBtn.setBackground(btnBackground);
        arrayBtn.setForeground(Color.WHITE);
        arrayBtn.setOpaque(true);
        arrayBtn.setBorderPainted(false);

        JButton loopBtn = new JButton("Loop");
        loopBtn.setBounds(620, 420, 180, 50);
        loopBtn.addActionListener(this);
        loopBtn.setBackground(btnBackground);
        loopBtn.setForeground(Color.WHITE);
        loopBtn.setOpaque(true);
        loopBtn.setBorderPainted(false);

        JButton conditionalBtn = new JButton("Conditional");
        conditionalBtn.setBounds(620, 420, 180, 50);
        conditionalBtn.addActionListener(this);
        conditionalBtn.setBackground(btnBackground);
        conditionalBtn.setForeground(Color.WHITE);
        conditionalBtn.setOpaque(true);
        conditionalBtn.setBorderPainted(false);

        JButton functionBtn = new JButton("Function");
        functionBtn.setBounds(420, 520, 180, 50);
        functionBtn.addActionListener(this);
        functionBtn.setBackground(btnBackground);
        functionBtn.setForeground(Color.WHITE);
        functionBtn.setOpaque(true);
        functionBtn.setBorderPainted(false);

        JButton oopsBtn = new JButton("OOP");
        oopsBtn.setBounds(620, 520, 180, 50);
        oopsBtn.addActionListener(this);
        oopsBtn.setBackground(btnBackground);
        oopsBtn.setForeground(Color.WHITE);
        oopsBtn.setOpaque(true);
        oopsBtn.setBorderPainted(false);

        JButton exitBtn = new JButton("Exit Quiz");
        exitBtn.setBounds(820, 520, 180, 50);
        exitBtn.addActionListener(this);
        exitBtn.setBackground(btnBackground);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setOpaque(true);
        exitBtn.setBorderPainted(false);

        frame.add(title);
        frame.add(arrayBtn);
        frame.add(loopBtn);
        frame.add(conditionalBtn);
        frame.add(functionBtn);
        frame.add(oopsBtn);
        frame.add(exitBtn);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        command = e.getActionCommand();
        if (command.equals("Array")) {
            quizRunner.startQuiz("Arrays", quizStorage.arraysQuestions, quizStorage.arraysOptions, quizStorage.arraysAnswers);
        } else if (command.equals("Loop")) {
            quizRunner.startQuiz("Loops", quizStorage.loopsQuestions, quizStorage.loopsOptions, quizStorage.loopsAnswers);
        } else if (command.equals("Conditional")) {
            quizRunner.startQuiz("Conditional Statements", quizStorage.condQuestions, quizStorage.condOptions, quizStorage.condAnswers);
        } else if (command.equals("Function")) {
            quizRunner.startQuiz("Functions / Methods", quizStorage.funcQuestions, quizStorage.funcOptions, quizStorage.funcAnswers);
        } else if (command.equals("OOP")) {
            quizRunner.startQuiz("Object-Oriented Programming Basics", quizStorage.oopQuestions, quizStorage.oopOptions, quizStorage.oopAnswers);
        } else if (command.equals("Exit Quiz")) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new mainMenu();
    }
}
