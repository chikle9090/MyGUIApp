import java.awt.*;

public class ThemeManager {

    public static Color bgColor = new Color(230, 220, 255);
    public static Color buttonColor = new Color(150, 120, 255);
    public static Color textColor = new Color(50, 0, 100);

    public static void setLightTheme() {
        bgColor = Color.WHITE;
        buttonColor = new Color(200, 200, 255);
        textColor = Color.BLACK;
    }

    public static void setDarkTheme() {
        bgColor = new Color(40, 40, 40);
        buttonColor = new Color(90, 90, 200);
        textColor = Color.WHITE;
    }

    public static void setPinkTheme() {
        bgColor = new Color(255, 200, 220);
        buttonColor = new Color(255, 120, 180);
        textColor = new Color(100, 0, 50);
    }
}
