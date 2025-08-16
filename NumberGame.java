import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.awt.*;

class NumberGame implements ActionListener {
    int clickedIndex, emptyIndex = 8, moves = 0;
    JButton[] jButtons = new JButton[9];
    JFrame jf;
    JLabel moveLabel;

    NumberGame() {
        jf = new JFrame("Sliding Puzzle Game");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new BorderLayout(10, 10));
        jf.setSize(400, 450);
        jf.setLocationRelativeTo(null);

        moveLabel = new JLabel("Moves: 0", SwingConstants.CENTER);
        moveLabel.setFont(new Font("Arial", Font.BOLD, 18));
        jf.add(moveLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        gridPanel.setBackground(Color.DARK_GRAY);
        jf.add(gridPanel, BorderLayout.CENTER);

        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            nums.add(i + 1);
        }
        Collections.shuffle(nums);

        for (int i = 0; i < 8; i++) {
            jButtons[i] = new JButton(String.valueOf(nums.get(i)));
            styleButton(jButtons[i]);
            jButtons[i].addActionListener(this);
            gridPanel.add(jButtons[i]);
        }

        jButtons[8] = new JButton(" ");
        styleButton(jButtons[8]);
        jButtons[8].addActionListener(this);
        gridPanel.add(jButtons[8]);

        JButton restart = new JButton("Restart");
        restart.setFont(new Font("Arial", Font.BOLD, 16));
        restart.addActionListener(e -> resetGame(gridPanel));
        jf.add(restart, BorderLayout.SOUTH);

        jf.setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Arial", Font.BOLD, 28));
        btn.setBackground(new Color(220, 220, 220));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
    }

    private void resetGame(JPanel gridPanel) {
        moves = 0;
        moveLabel.setText("Moves: 0");
        gridPanel.removeAll();

        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i < 8; i++) nums.add(i + 1);
        Collections.shuffle(nums);

        for (int i = 0; i < 8; i++) {
            jButtons[i].setText(String.valueOf(nums.get(i)));
            gridPanel.add(jButtons[i]);
        }
        jButtons[8].setText(" ");
        gridPanel.add(jButtons[8]);

        emptyIndex = 8;
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    public void actionPerformed(ActionEvent ae) {
        String clicked = ae.getActionCommand();

        for (int i = 0; i < 9; i++) {
            if (clicked.equals(jButtons[i].getText())) {
                clickedIndex = i;
                break;
            }
        }

        if (Math.abs(clickedIndex - emptyIndex) == 1 || Math.abs(clickedIndex - emptyIndex) == 3) {
            jButtons[emptyIndex].setText(jButtons[clickedIndex].getText());
            jButtons[clickedIndex].setText(" ");
            emptyIndex = clickedIndex;

            moves++;
            moveLabel.setText("Moves: " + moves);

            boolean won = true;
            for (int i = 0; i < 8; i++) {
                if (!jButtons[i].getText().equals(String.valueOf(i + 1))) {
                    won = false;
                    break;
                }
            }
            if (won && jButtons[8].getText().equals(" ")) {
                JOptionPane.showMessageDialog(jf, "Game Completed in " + moves + " moves! 🎉");
            }
        }
    }

    public static void main(String[] args) {
        new NumberGame();
    }
}
