import javax.swing.*;
import java.awt.*;

public class GreetingPage {

    JFrame frame;

    public GreetingPage() {

        frame = new JFrame("Greeting Page");
        frame.setSize(500, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("Greeting Generator 💜", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(80, 20, 330, 40);
        title.setForeground(ThemeManager.textColor);
        frame.add(title);

        JLabel nameLabel = new JLabel("Enter your name:");
        nameLabel.setBounds(30, 80, 200, 25);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(30, 110, 200, 30);
        frame.add(nameField);

        JButton greetBtn = new JButton("Greet Me");
        greetBtn.setBounds(260, 110, 150, 30);
        greetBtn.setBackground(ThemeManager.buttonColor);
        greetBtn.setForeground(Color.WHITE);
        frame.add(greetBtn);

        JLabel output = new JLabel("", SwingConstants.CENTER);
        output.setBounds(50, 170, 400, 40);
        output.setFont(new Font("Arial", Font.BOLD, 18));
        output.setForeground(ThemeManager.textColor);
        frame.add(output);

        greetBtn.addActionListener(e -> {
            String name = nameField.getText();
            if (name.isEmpty())
                output.setText("Please type your name!");
            else
                output.setText("✨ Hello, " + name + "! ✨");
        });

        JButton back = new JButton("Back");
        back.setBounds(180, 300, 120, 35);
        back.addActionListener(e -> { frame.dispose(); new HomePage(); });
        frame.add(back);

        frame.setVisible(true);
    }
}
