import java.util.Random;
import javax.swing.*;

public class LudoGame {
    static int score1 = 0;
    static int score2 = 0;
    static boolean player1Turn = true; // turn control

    public static void main(String args[]) {

        JFrame frame = new JFrame("Ludo Game");
        JButton b1 = new JButton("Player 1");
        JButton b2 = new JButton("Player 2");

        ImageIcon img = new ImageIcon("1.jpg");
        JLabel l1 = new JLabel(img);

        JLabel Score1 = new JLabel("P1 Score: 0");
        JLabel Score2 = new JLabel("P2 Score: 0");

        Score1.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 20));
        Score2.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 20));

        frame.setLayout(null);
        frame.setSize(700, 700);

    
        Score1.setBounds(100, 350, 200, 70); // left
        Score2.setBounds(400, 350, 200, 70); // right

        // Buttons
        b1.setBounds(100, 450, 200, 70);
        b2.setBounds(400, 450, 200, 70);

        // Initially: Player 1 active
        b1.setEnabled(true);
        b2.setEnabled(false);

        // Player 1
        b1.addActionListener(e -> {
            Random rand = new Random();
            int num = rand.nextInt(6) + 1;

            score1 += num;
            Score1.setText("P1 Score: " + score1);

            l1.setIcon(new ImageIcon(num + ".jpg"));

            if (score1 >= 30) {
                JOptionPane.showMessageDialog(frame, "Player 1 Wins!");
                score1 = 0;
                score2 = 0;
                Score1.setText("P1 Score: 0");
                Score2.setText("P2 Score: 0");
            }

            // switch turn
            player1Turn = false;
            b1.setEnabled(false);
            b2.setEnabled(true);
        });

        // Player 2
        b2.addActionListener(e -> {
            Random rand = new Random();
            int num = rand.nextInt(6) + 1;

            score2 += num;
            Score2.setText("P2 Score: " + score2);

            l1.setIcon(new ImageIcon(num + ".jpg"));

            if (score2 >= 30) {
                JOptionPane.showMessageDialog(frame, "Player 2 Wins!");
                score1 = 0;
                score2 = 0;
                Score1.setText("P1 Score: 0");
                Score2.setText("P2 Score: 0");
            }

            // switch turn
            player1Turn = true;
            b1.setEnabled(true);
            b2.setEnabled(false);
        });

        l1.setBounds(10, 10, 400, 400);

        frame.add(l1);
        frame.add(b1);
        frame.add(b2);
        frame.add(Score1);
        frame.add(Score2);

        frame.setVisible(true);
    }
}