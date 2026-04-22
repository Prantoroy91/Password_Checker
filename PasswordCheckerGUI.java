import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class PasswordCheckerGUI {

    public static String generateStrongPassword() {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*";

        String all = upper + lower + numbers + symbols;
        Random rand = new Random();

        StringBuilder password = new StringBuilder();

        password.append(upper.charAt(rand.nextInt(upper.length())));
        password.append(lower.charAt(rand.nextInt(lower.length())));
        password.append(numbers.charAt(rand.nextInt(numbers.length())));
        password.append(symbols.charAt(rand.nextInt(symbols.length())));

        for (int i = 4; i < 10; i++) {
            password.append(all.charAt(rand.nextInt(all.length())));
        }

        return password.toString();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Password Strength Checker");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label = new JLabel("Enter Password:");
        label.setBounds(30, 30, 150, 25);
        frame.add(label);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 30, 140, 25);
        frame.add(passwordField);

        JButton toggleButton = new JButton("Show");
        toggleButton.setBounds(300, 30, 70, 25);
        frame.add(toggleButton);

        JButton checkButton = new JButton("Check");
        checkButton.setBounds(130, 80, 120, 30);
        frame.add(checkButton);

        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(130, 130, 200, 25);
        frame.add(resultLabel);

        JTextArea suggestions = new JTextArea();
        suggestions.setBounds(50, 160, 300, 100);
        suggestions.setEditable(false);
        frame.add(suggestions);

        JLabel generatedLabel = new JLabel("");
        generatedLabel.setBounds(50, 270, 300, 25);
        frame.add(generatedLabel);

        toggleButton.addActionListener(new ActionListener() {
            boolean isVisible = false;

            public void actionPerformed(ActionEvent e) {
                if (isVisible) {
                    passwordField.setEchoChar('*');
                    toggleButton.setText("Show");
                    isVisible = false;
                } else {
                    passwordField.setEchoChar((char) 0);
                    toggleButton.setText("Hide");
                    isVisible = true;
                }
            }
        });

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String password = new String(passwordField.getPassword());
                int score = 0;
                String tips = "";

                if (password.length() >= 8) score++;
                else tips += "- Use at least 8 characters\n";

                if (password.matches(".*[A-Z].*")) score++;
                else tips += "- Add uppercase letters\n";

                if (password.matches(".*[a-z].*")) score++;
                else tips += "- Add lowercase letters\n";

                if (password.matches(".*[0-9].*")) score++;
                else tips += "- Include numbers\n";

                if (password.matches(".*[!@#$%^&*()].*")) score++;
                else tips += "- Add special characters\n";

                if (score <= 2) {
                    resultLabel.setText("Weak ❌");
                    resultLabel.setForeground(Color.RED);
                } else if (score <= 4) {
                    resultLabel.setText("Medium ⚠️");
                    resultLabel.setForeground(Color.ORANGE);
                } else {
                    resultLabel.setText("Strong ✅");
                    resultLabel.setForeground(Color.GREEN);
                }

                suggestions.setText(tips);

                if (score <= 4) {
                    String strongPass = generateStrongPassword();
                    generatedLabel.setText("Suggested Strong Password: " + strongPass);
                } else {
                    generatedLabel.setText("");
                }
            }
        });

        frame.setVisible(true);
    }
}