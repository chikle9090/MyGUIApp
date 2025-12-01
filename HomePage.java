import javax.swing.*;
import java.awt.*;

public class HomePage {

    JFrame frame;

    public HomePage() {
        frame = new JFrame("Home Page – My GUI App");
        frame.setSize(500, 480);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("Welcome, Anushka! ❤️", SwingConstants.CENTER);
        title.setBounds(50, 20, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(ThemeManager.textColor);
        frame.add(title);

        JButton greetBtn = createButton("Greeting Page", 80);
        greetBtn.addActionListener(e -> { frame.dispose(); new GreetingPage(); });

        JButton calcBtn = createButton("Calculator", 140);
        calcBtn.addActionListener(e -> { frame.dispose(); new CalculatorPage(); });

        JButton convBtn = createButton("Temp Converter", 200);
        convBtn.addActionListener(e -> { frame.dispose(); new ConverterPage(); });

        JButton moodBtn = createButton("Mood Selector", 260);
        moodBtn.addActionListener(e -> { frame.dispose(); new MoodPage(); });

        JButton wordBtn = createButton("Word Counter", 320);
        wordBtn.addActionListener(e -> { frame.dispose(); new WordCounterPage(); });

        frame.add(greetBtn);
        frame.add(calcBtn);
        frame.add(convBtn);
        frame.add(moodBtn);
        frame.add(wordBtn);

        frame.setVisible(true);
    }

    private JButton createButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(150, y, 200, 40);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(ThemeManager.buttonColor);
        btn.setForeground(Color.WHITE);
        return btn;
    }
}
