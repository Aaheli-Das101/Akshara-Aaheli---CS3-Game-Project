
import java.awt.*;
import javax.swing.*;

public class exitDoor {

    private Rectangle doorBounds;
    private boolean open;

    // Door images
    private ImageIcon waterDoor;
    private ImageIcon fireDoor;
    private ImageIcon openDoor;

    public exitDoor(int x, int y, int size) {

        // Position of the door inside the final tile
        doorBounds = new Rectangle(x + 25, y + 15, size - 50, size - 15);

        open = false;

        // Load the images
        waterDoor = new ImageIcon("waterDoor.png");
        fireDoor = new ImageIcon("fireDoor.png");
        openDoor = new ImageIcon("openDoor.png");
    }

    // Opens the door
    public void openDoor() {
        open = true;
    }

    // Closes the door
    public void closeDoor() {
        open = false;
    }

    // Checks whether the door is open
    public boolean isOpen() {
        return open;
    }

    // Checks whether the player entered the open door
    public boolean playerEntered(Player p) {

        if (open && doorBounds.intersects(p.getBounds())) {
            return true;
        }

        return false;
    }

    // Returns the door's position
    public Rectangle getBounds() {
        return doorBounds;
    }

    // Draws the correct door based on character and door state
    public void draw(Graphics window, boolean waterFire) {

        if (open) {
            window.drawImage(openDoor.getImage(),
                    doorBounds.x, doorBounds.y,
                    doorBounds.width, doorBounds.height, null);
        }
        else if (waterFire) {
            window.drawImage(waterDoor.getImage(),
                    doorBounds.x, doorBounds.y,
                    doorBounds.width, doorBounds.height, null);
        }
        else {
            window.drawImage(fireDoor.getImage(),
                    doorBounds.x, doorBounds.y,
                    doorBounds.width, doorBounds.height, null);
        }
    }
}