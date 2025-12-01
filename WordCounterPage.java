import javax.swing.*;
import java.awt.*;

public class WordCounterPage {

    JFrame frame;

    public WordCounterPage() {

        frame = new JFrame("Word Counter");
        frame.setSize(550, 470);
        frame.setLayout(null);
        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("Word Counter Tool ✍️", SwingConstants.CENTER);
        title.setBounds(80, 20, 350, 40);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(title);

        JTextArea text = new JTextArea();
        text.setBounds(50, 80, 430, 200);
        text.setFont(new Font("Arial", Font.PLAIN, 14));
        text.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        // ⭐ ADD THESE TWO LINES
        text.setLineWrap(true);        // Wrap text when it reaches the end
        text.setWrapStyleWord(true);   // Wrap full words (not breaking letters)

        frame.add(text);


        JLabel output = new JLabel("", SwingConstants.CENTER);
        output.setBounds(100, 310, 350, 40);
        output.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(output);

        JButton count = new JButton("Count Words");
        count.setBounds(200, 360, 150, 35);
        count.addActionListener(e -> {
            String txt = text.getText().trim();
            int words = txt.isEmpty() ? 0 : txt.split("\\s+").length;
            output.setText("Words: " + words);
        });
        frame.add(count);

        JButton back = new JButton("Back");
        back.setBounds(210, 410, 120, 35);
        back.addActionListener(e -> { frame.dispose(); new HomePage(); });
        frame.add(back);

        frame.setVisible(true);
    }
}
