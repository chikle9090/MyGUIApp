import javax.swing.*;
import java.awt.*;

public class CalculatorPage {

    JFrame frame;

    public CalculatorPage() {

        frame = new JFrame("Calculator");
        frame.setSize(480, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("Simple Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(70, 20, 350, 40);
        frame.add(title);

        JTextField n1 = new JTextField();
        n1.setBounds(60, 90, 150, 35);
        frame.add(n1);

        JTextField n2 = new JTextField();
        n2.setBounds(260, 90, 150, 35);
        frame.add(n2);

        JLabel result = new JLabel("Result: ", SwingConstants.CENTER);
        result.setBounds(80, 220, 300, 40);
        result.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(result);

        JButton add = opBtn("+", 80, 150);
        JButton sub = opBtn("-", 160, 150);
        JButton mul = opBtn("*", 240, 150);
        JButton div = opBtn("/", 320, 150);

        frame.add(add); frame.add(sub); frame.add(mul); frame.add(div);

        add.addActionListener(e -> result.setText("Result: " + (num(n1) + num(n2))));
        sub.addActionListener(e -> result.setText("Result: " + (num(n1) - num(n2))));
        mul.addActionListener(e -> result.setText("Result: " + (num(n1) * num(n2))));
        div.addActionListener(e -> {
            if (num(n2) == 0) result.setText("Cannot divide by zero!");
            else result.setText("Result: " + (num(n1) / num(n2)));
        });

        JButton back = new JButton("Back");
        back.setBounds(180, 300, 120, 35);
        back.addActionListener(e -> { frame.dispose(); new HomePage(); });
        frame.add(back);

        frame.setVisible(true);
    }

    private int num(JTextField t) {
        try { return Integer.parseInt(t.getText()); }
        catch(Exception e) { return 0; }
    }

    private JButton opBtn(String txt, int x, int y) {
        JButton btn = new JButton(txt);
        btn.setBounds(x, y, 60, 40);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(ThemeManager.buttonColor);
        btn.setForeground(Color.WHITE);
        return btn;
    }
}
