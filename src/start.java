import java.awt.*;
import javax.swing.*;

public class start extends JPanel {

    private ImageIcon background;
    private ImageIcon waterGirl;
    private ImageIcon fireBoy;

    public start() {
        background = new ImageIcon("startScreen.png");
        waterGirl = new ImageIcon("watergirl.png");
        fireBoy = new ImageIcon("fireboy.png");
    }

    public void draw(Graphics window, int width, int height, boolean selectedWaterGirl) {

        // Draw a black background first so there is no white screen

        // Draw the background image across the entire screen
        window.drawImage(background.getImage(), 0, 0, width, height, this);

        // Title
        window.setColor(Color.WHITE);
        window.setFont(new Font("Papyrus", Font.BOLD, 75));

        String title = "FIREBOY OR WATERGIRL";
        FontMetrics metrics = window.getFontMetrics();
        int titleX = (width - metrics.stringWidth(title)) / 2;

        window.drawString(title, titleX, 150);

        // Display the currently selected character
        ImageIcon selectedCharacter;

        if (selectedWaterGirl) {
            selectedCharacter = waterGirl;
        }
        else {
            selectedCharacter = fireBoy;
        }

        window.drawImage(selectedCharacter.getImage(),
                width / 2 - 75, height / 2 - 150,
                150, 150, null);

        // Display selected character's name
        window.setFont(new Font("Papyrus", Font.PLAIN, 35));

        String characterName;

        if (selectedWaterGirl) {
            characterName = "WATERGIRL";
        }
        else {
            characterName = "FIREBOY";
        }

        metrics = window.getFontMetrics();
        int nameX = (width - metrics.stringWidth(characterName)) / 2;

        window.drawString(characterName, nameX, height / 2 + 50);

        // Instructions
        window.setFont(new Font("Papyrus", Font.PLAIN, 25));

        String switchText = "Press E to switch characters";
        String startText = "Press ENTER to start";

        metrics = window.getFontMetrics();
        int switchX = (width - metrics.stringWidth(switchText)) / 2;

        window.drawString(switchText, switchX, height - 150);

        metrics = window.getFontMetrics();
        int startX = (width - metrics.stringWidth(startText)) / 2;

        window.drawString(startText, startX, height - 100);
    }
}