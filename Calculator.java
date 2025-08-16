import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Calculator implements ActionListener {
    JTextField display;
    String operator;
    double first, second;

    Calculator() {
         JFrame jfrm = new JFrame();
        jfrm.setLayout(new BorderLayout(10, 10));
        jfrm.setSize(400, 600);
        jfrm.setTitle("Simple Calculator");
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrm.setLocationRelativeTo(null);

        JPanel displayPanel = new JPanel(new BorderLayout());
        display = new JTextField();
        display = new JTextField(38);
        display.setEditable(false);
        display.setFont(new Font("Roboto", Font.PLAIN, 22));
        display.setForeground(Color.DARK_GRAY);
        display.setPreferredSize(new Dimension(100, 40));
        displayPanel.add(display);
        JPanel buttonPanel = new JPanel();
        displayPanel.setBackground(new Color(220, 200, 250));
        buttonPanel.setBackground(new Color(220, 200, 250));
        buttonPanel.setLayout(new GridLayout(6, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        String[] buttons = { "7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", ".", "0", "=", "+", "<-", "C",
                "√", "pow", "sin", "cos", "tan", "log" };
        for (String digit : buttons) {
            JButton b = new JButton(digit);
            b.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 21));
            b.setBackground(new Color(150, 205, 255));
            b.setFocusable(false);
            b.addActionListener(this);
            b.setBorder(BorderFactory.createLineBorder(Color.gray, 3, true));
            buttonPanel.add(b);
        }

        jfrm.add(displayPanel, BorderLayout.NORTH);
        jfrm.add(buttonPanel);
        jfrm.setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if ("0123456789".indexOf(s) != -1) 
            display.setText(display.getText() + s);
        else if (s.equals("<-")) {
            String current = display.getText();
            if (!current.isEmpty()) {
                display.setText(current.substring(0, current.length() - 1));
            }
        }
        else if (s.equals(".")) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }
        else if (s.equals("C")) {
            display.setText("");
            operator = null;
            first = 0;
            second = 0;
        } else if ("+-*/".indexOf(s) != -1 || s.equals("pow")) {
            operator = s;
            first = Double.parseDouble(display.getText());
            display.setText("");
        } else if (s.equals("=")) {
            second = Double.parseDouble(display.getText());
            double result = 0;
            switch (operator) {
                case "+":
                    result = first + second;
                    break;
                case "-":
                    result = first - second;
                    break;
                case "*":
                    result = first * second;
                    break;
                case "/":
                    result = second != 0 ? first / second : 0;
                    break;
                case "sin":
                    result = Math.sin(Math.toRadians((second)));
                    break;
                case "cos":
                    result = Math.cos(Math.toRadians(second));
                    break;
                case "tan":
                    result = Math.tan(Math.toRadians(second));
                    break;
                case "log":
                    result = Math.log10(second);
                    break;
                case "√":
                    result = Math.sqrt(second);
                    break;
                case "pow":
                    result = Math.pow(first, second);
                    break;
            }
            display.setText(String.format("%.4f", result));

        }
        else {
            operator = s;
            display.setText("");
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Calculator();
            }
        });
    }
}
