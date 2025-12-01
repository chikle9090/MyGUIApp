import javax.swing.*;
import java.awt.*;

public class ConverterPage {

    JFrame frame;

    public ConverterPage() {

        frame = new JFrame("Temperature Converter");
        frame.setSize(480, 350);
        frame.setLayout(null);
        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("Celsius ↔ Fahrenheit", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(60, 20, 350, 40);
        frame.add(title);

        JTextField input = new JTextField();
        input.setBounds(60, 100, 150, 35);
        frame.add(input);

        JLabel result = new JLabel("", SwingConstants.CENTER);
        result.setBounds(60, 200, 350, 40);
        result.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(result);

        JButton ctof = new JButton("C → F");
        ctof.setBounds(260, 100, 80, 35);
        ctof.setBackground(ThemeManager.buttonColor);
        ctof.setForeground(Color.WHITE);
        frame.add(ctof);

        JButton ftoc = new JButton("F → C");
        ftoc.setBounds(350, 100, 80, 35);
        ftoc.setBackground(ThemeManager.buttonColor);
        ftoc.setForeground(Color.WHITE);
        frame.add(ftoc);

        ctof.addActionListener(e -> {
            double c = Double.parseDouble(input.getText());
            result.setText("Result: " + (c * 9/5 + 32) + " °F");
        });

        ftoc.addActionListener(e -> {
            double f = Double.parseDouble(input.getText());
            result.setText("Result: " + ((f - 32) * 5/9) + " °C");
        });

        JButton back = new JButton("Back");
        back.setBounds(180, 260, 120, 35);
        back.addActionListener(e -> { frame.dispose(); new HomePage(); });
        frame.add(back);

        frame.setVisible(true);
    }
}
