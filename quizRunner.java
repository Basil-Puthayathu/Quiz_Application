import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

public class quizRunner {

    // ── Colours ──────────────────────────────────────────────────────────────
    private static final Color BG          = new Color(9,  13,  20);
    private static final Color ACCENT      = new Color(160, 21, 62);
    private static final Color BTN_DEFAULT = new Color(40,  45,  60);
    private static final Color BTN_HOVER   = new Color(60,  65,  85);
    private static final Color GREEN       = new Color(39, 174, 96);
    private static final Color RED         = new Color(192, 57, 43);
    private static final Color WHITE       = Color.WHITE;
    private static final Color MUTED       = new Color(160, 160, 180);

    public static void startQuiz(String topicName, String[] questions,String[][] options,char[] answers) {

        // ── State ─────────────────────────────────────────────────────────────
        final int[]     currentQ    = {0};
        final int[]     correct     = {0};
        final int[]     wrong       = {0};
        final char[]    selected    = {0};      // 0 = nothing chosen yet
        final boolean[] answered    = {false};  // locked after Submit

        // ── Frame ─────────────────────────────────────────────────────────────
        JFrame frame = new JFrame(topicName + " Quiz");
        frame.setSize(1650, 1080);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(BG);

        // ── Progress label  (top-left) ────────────────────────────────────────
        JLabel progressLabel = new JLabel("Question 1 of " + questions.length);
        progressLabel.setBounds(60, 30, 400, 35);
        progressLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        progressLabel.setForeground(MUTED);
        frame.add(progressLabel);

        // ── Topic label  (top-centre) ─────────────────────────────────────────
        JLabel topicLabel = new JLabel(topicName, SwingConstants.CENTER);
        topicLabel.setBounds(500, 30, 650, 35);
        topicLabel.setFont(new Font("Arial", Font.BOLD, 22));
        topicLabel.setForeground(WHITE);
        frame.add(topicLabel);

        // ── Score label  (top-right) ──────────────────────────────────────────
        JLabel scoreLabel = new JLabel("Score: 0", SwingConstants.RIGHT);
        scoreLabel.setBounds(1200, 30, 380, 35);
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        scoreLabel.setForeground(MUTED);
        frame.add(scoreLabel);

        // ── Question label ────────────────────────────────────────────────────
        JLabel questionLabel = new JLabel(
            "<html><div style='width:750px;'>" + questions[0] + "</div></html>");
        questionLabel.setBounds(440, 200, 780, 140);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 24));
        questionLabel.setForeground(WHITE);
        frame.add(questionLabel);

        // ── Feedback label (hidden until Submit) ─────────────────────────────
        JLabel feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setBounds(440, 720, 780, 45);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 20));
        feedbackLabel.setForeground(WHITE);
        feedbackLabel.setOpaque(true);
        feedbackLabel.setBackground(BG);
        feedbackLabel.setVisible(false);
        frame.add(feedbackLabel);

        // ── Option buttons ────────────────────────────────────────────────────
        char[] labels = {'A', 'B', 'C', 'D'};
        JButton[] optBtns = new JButton[4];
        int[] yPos = {380, 450, 520, 590};

        for (int b = 0; b < 4; b++) {
            final int idx = b;
            JButton btn = new JButton(options[0][b]);
            btn.setBounds(440, yPos[b], 780, 55);
            btn.setBackground(BTN_DEFAULT);
            btn.setForeground(WHITE);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFont(new Font("Arial", Font.PLAIN, 17));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));
            btn.setFocusPainted(false);

            // Hover effect
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    if (!answered[0] && selected[0] != labels[idx])
                        btn.setBackground(BTN_HOVER);
                }
                public void mouseExited(java.awt.event.MouseEvent e) {
                    if (!answered[0] && selected[0] != labels[idx])
                        btn.setBackground(BTN_DEFAULT);
                }
            });

            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (answered[0]) return;  
                    for (JButton ob : optBtns) ob.setBackground(BTN_DEFAULT);
                    btn.setBackground(ACCENT);
                    selected[0] = labels[idx];
                }
            });

            optBtns[b] = btn;
            frame.add(btn);
        }

        // ── Submit button ─────────────────────────────────────────────────────
        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(440, 670, 370, 50);
        submitBtn.setBackground(ACCENT);
        submitBtn.setForeground(WHITE);
        submitBtn.setOpaque(true);
        submitBtn.setBorderPainted(false);
        submitBtn.setFont(new Font("Arial", Font.BOLD, 18));
        submitBtn.setFocusPainted(false);
        frame.add(submitBtn);

        // ── Next button (hidden until after Submit) ───────────────────────────
        JButton nextBtn = new JButton("Next →");
        nextBtn.setBounds(850, 670, 370, 50);
        nextBtn.setBackground(new Color(30, 100, 200));
        nextBtn.setForeground(WHITE);
        nextBtn.setOpaque(true);
        nextBtn.setBorderPainted(false);
        nextBtn.setFont(new Font("Arial", Font.BOLD, 18));
        nextBtn.setVisible(false);
        nextBtn.setFocusPainted(false);
        frame.add(nextBtn);

        // ── Submit logic ──────────────────────────────────────────────────────
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selected[0] == 0) {
                    feedbackLabel.setText("⚠  Please select an answer first.");
                    feedbackLabel.setBackground(new Color(80, 60, 10));
                    feedbackLabel.setVisible(true);
                    return;
                }
                if (answered[0]) return;

                answered[0] = true;
                int q = currentQ[0];
                char correctChar = answers[q];

                // Colour all buttons: green = correct, red = wrong pick
                for (int b = 0; b < 4; b++) {
                    if (labels[b] == correctChar) {
                        optBtns[b].setBackground(GREEN);
                    } else if (labels[b] == selected[0]) {
                        optBtns[b].setBackground(RED);
                    }
                }

                if (selected[0] == correctChar) {
                    correct[0]++;
                    feedbackLabel.setText("✔  Correct!");
                    feedbackLabel.setBackground(new Color(20, 80, 40));
                } else {
                    wrong[0]++;
                    feedbackLabel.setText("✘  Wrong! Correct answer: " + correctChar);
                    feedbackLabel.setBackground(new Color(80, 20, 20));
                }
                feedbackLabel.setVisible(true);
                scoreLabel.setText("Score: " + correct[0]);

                // Swap Submit → Next
                submitBtn.setVisible(false);
                nextBtn.setVisible(true);

                // Last question: rename Next to "See Results"
                if (q == questions.length - 1) {
                    nextBtn.setText("See Results");
                }
            }
        });

        // ── Next / See Results logic ──────────────────────────────────────────
        nextBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int q = currentQ[0];

                if (q == questions.length - 1) {
                    // Show results screen
                    showResults(frame, topicName, questions.length, correct[0], wrong[0]);
                    return;
                }

                // Advance to next question
                currentQ[0]++;
                int nq = currentQ[0];
                selected[0] = 0;
                answered[0] = false;

                // Update UI
                progressLabel.setText("Question " + (nq + 1) + " of " + questions.length);
                questionLabel.setText(
                    "<html><div style='width:750px;'>" + questions[nq] + "</div></html>");

                for (int b = 0; b < 4; b++) {
                    optBtns[b].setText(options[nq][b]);
                    optBtns[b].setBackground(BTN_DEFAULT);
                }

                feedbackLabel.setVisible(false);
                nextBtn.setVisible(false);
                submitBtn.setVisible(true);

                if (nq == questions.length - 1) {
                    nextBtn.setText("See Results");
                }
            }
        });

        frame.setVisible(true);
    }

    // ── Results Screen ────────────────────────────────────────────────────────
    private static void showResults(JFrame quizFrame,String topicName,int total,int correct,int wrong) {
        quizFrame.dispose();

        // ── Save result to file ───────────────────────────────────────────────
        saveResult(topicName, total, correct, wrong);

        JFrame rf = new JFrame("Quiz Results");
        rf.setSize(1650, 1080);
        rf.setLayout(null);
        rf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rf.getContentPane().setBackground(BG);

        // ── Card panel ────────────────────────────────────────────────────────
        JPanel card = new JPanel();
        card.setBounds(525, 200, 600, 560);
        card.setLayout(null);
        card.setBackground(new Color(20, 25, 38));
        card.setBorder(BorderFactory.createLineBorder(new Color(160, 21, 62), 2));
        rf.add(card);

        // Title
        JLabel title = new JLabel("Quiz Complete!", SwingConstants.CENTER);
        title.setBounds(0, 30, 600, 50);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(WHITE);
        card.add(title);

        // Topic
        JLabel topicLbl = new JLabel("Topic: " + topicName, SwingConstants.CENTER);
        topicLbl.setBounds(0, 90, 600, 35);
        topicLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        topicLbl.setForeground(MUTED);
        card.add(topicLbl);

        // Divider
        JPanel divider = new JPanel();
        divider.setBounds(60, 140, 480, 2);
        divider.setBackground(ACCENT);
        card.add(divider);

        // Stats
        int skipped = total - correct - wrong;
        String[][] stats = {
            {"Total Questions", String.valueOf(total)},
            {"Correct",         String.valueOf(correct)},
            {"Wrong",           String.valueOf(wrong)},
            {"Skipped",         String.valueOf(skipped)},
            {"Score",           String.format("%.0f%%", (correct * 100.0) / total)}
        };
        Color[] statColors = {WHITE, GREEN, RED, MUTED, new Color(255, 200, 50)};
        int yOff = 165;
        for (int i = 0; i < stats.length; i++) {
            JLabel lbl  = new JLabel(stats[i][0]);
            lbl.setBounds(60, yOff, 280, 40);
            lbl.setFont(new Font("Arial", Font.PLAIN, 20));
            lbl.setForeground(MUTED);
            card.add(lbl);

            JLabel val = new JLabel(stats[i][1], SwingConstants.RIGHT);
            val.setBounds(260, yOff, 280, 40);
            val.setFont(new Font("Arial", Font.BOLD, 22));
            val.setForeground(statColors[i]);
            card.add(val);

            yOff += 55;
        }

        // Grade message
        String grade;
        Color gradeColor;
        double pct = (correct * 100.0) / total;
        if      (pct >= 90) { grade = "Excellent!";   gradeColor = GREEN; }
        else if (pct >= 70) { grade = "Good Job!";    gradeColor = new Color(255, 200, 50); }
        else if (pct >= 50) { grade = "Keep Trying!"; gradeColor = new Color(230, 130, 30); }
        else                { grade = "Need More Practice"; gradeColor = RED; }

        JLabel gradeLbl = new JLabel(grade, SwingConstants.CENTER);
        gradeLbl.setBounds(0, yOff + 5, 600, 45);
        gradeLbl.setFont(new Font("Arial", Font.BOLD, 24));
        gradeLbl.setForeground(gradeColor);
        card.add(gradeLbl);

        // ── Buttons ───────────────────────────────────────────────────────────
        JButton mainMenuBtn = new JButton("← Main Menu");
        mainMenuBtn.setBounds(525, 790, 270, 55);
        mainMenuBtn.setBackground(ACCENT);
        mainMenuBtn.setForeground(WHITE);
        mainMenuBtn.setOpaque(true);
        mainMenuBtn.setBorderPainted(false);
        mainMenuBtn.setFont(new Font("Arial", Font.BOLD, 18));
        mainMenuBtn.setFocusPainted(false);
        mainMenuBtn.addActionListener(ev -> {
            rf.dispose();
            new mainMenu();
        });
        rf.add(mainMenuBtn);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(855, 790, 270, 55);
        exitBtn.setBackground(BTN_DEFAULT);
        exitBtn.setForeground(WHITE);
        exitBtn.setOpaque(true);
        exitBtn.setBorderPainted(false);
        exitBtn.setFont(new Font("Arial", Font.BOLD, 18));
        exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(ev -> System.exit(0));
        rf.add(exitBtn);

        rf.setVisible(true);
    }

    // ── Save result to results.txt ────────────────────────────────────────────
    private static void saveResult(String topicName, int total, int correct, int wrong) {
        String timestamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        int skipped = total - correct - wrong;
        double pct  = (correct * 100.0) / total;

        String grade;
        if      (pct >= 90) grade = "Excellent";
        else if (pct >= 70) grade = "Good Job";
        else if (pct >= 50) grade = "Keep Trying";
        else                grade = "Need More Practice";

        try (PrintWriter pw = new PrintWriter(new FileWriter("results.txt", true))) {
            pw.println("================================================");
            pw.println("Date & Time : " + timestamp);
            pw.println("Topic       : " + topicName);
            pw.println("------------------------------------------------");
            pw.println("Total       : " + total);
            pw.println("Correct     : " + correct);
            pw.println("Wrong       : " + wrong);
            pw.println("Skipped     : " + skipped);
            pw.printf ("Score       : %.0f%%%n", pct);
            pw.println("Grade       : " + grade);
            pw.println("================================================");
            pw.println();
        } catch (IOException ex) {
            System.err.println("Could not save result: " + ex.getMessage());
        }
    }
}
