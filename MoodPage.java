import javax.swing.*;
import java.awt.*;

public class MoodPage {

    JFrame frame;

    public MoodPage() {

        frame = new JFrame("Mood Selector");
        frame.setSize(500, 350);
        frame.setLayout(null);
        frame.getContentPane().setBackground(ThemeManager.bgColor);

        JLabel title = new JLabel("How Are You Feeling? 😊", SwingConstants.CENTER);
        title.setBounds(80, 20, 330, 40);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(title);

        String moods[] = {"Happy 😊", "Sad 😢", "Excited 🤩", "Tired 😴", "Angry 😡"};
        JComboBox<String> box = new JComboBox<>(moods);
        box.setBounds(160, 100, 180, 35);
        frame.add(box);

        JLabel output = new JLabel("", SwingConstants.CENTER);
        output.setBounds(40, 180, 420, 40);
        output.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(output);

        JButton show = new JButton("Show Mood");
        show.setBounds(190, 150, 120, 35);
        show.addActionListener(e -> output.setText("You are feeling: " + box.getSelectedItem()));
        frame.add(show);

        JButton back = new JButton("Back");
        back.setBounds(180, 260, 120, 35);
        back.addActionListener(e -> { frame.dispose(); new HomePage(); });
        frame.add(back);

        frame.setVisible(true);
    }
}
