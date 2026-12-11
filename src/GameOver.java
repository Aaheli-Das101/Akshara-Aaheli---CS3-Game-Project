import javax.swing.*;
import java.awt.*;

public class GameOver extends JPanel {
    //check if level completed in time
    public boolean levelCompleted;

    public GameOver (boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
    }

    public void draw(Graphics window, int w, int h) {
        //paint over everything
        window.setColor(Color.BLACK);
        window.fillRect(0, 0, getWidth(), getHeight());

        window.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 55));
        window.setColor(Color.WHITE);

        String message = "";
        String subtitle = "";

        if (levelCompleted)
        {
            message = "LEVEL COMPLETE!";
            subtitle = "You collected all the diamonds and escaped!!";
        }
        else
        {
            message = "TIME'S UP!";
            subtitle = "You ran out of time. \n Better luck next time...";
        }

        FontMetrics metrics = window.getFontMetrics(window.getFont());
        int x = (w - metrics.stringWidth(message)) / 2;
        int y = h / 2;
        window.drawString(message, x, y);

        window.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 40));
        window.setColor(Color.WHITE);
        metrics = window.getFontMetrics(window.getFont());
        x = (w - metrics.stringWidth(subtitle)) / 2;
        y += 70;
        window.drawString(subtitle, x, y);

        String playAgain = "To play again, press ENTER on the keyboard";
        window.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 25));
        window.setColor(Color.WHITE);
        metrics = window.getFontMetrics(window.getFont());
        x = (w - metrics.stringWidth(playAgain)) / 2;
        y += 70;
        window.drawString(playAgain, x, y);

        //centering main message and coding for the


    }


}
