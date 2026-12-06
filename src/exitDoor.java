import java.awt.*;

public class exitDoor {

    private Rectangle doorBounds;
    private boolean open;

    public exitDoor(int x, int y, int size) {

        // Door is positioned inside the final tile
        doorBounds = new Rectangle(x + 25, y + 15, size - 50, size - 15);

        open = false;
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

    // Checks whether the player has entered the door - use in collective method to see if new level should be generated
    public boolean playerEntered(Player p) {

        if (open && doorBounds.intersects(p.getBounds())) {
            return true;
        }

        return false;
    }

    // get hitbox of door
    public Rectangle getBounds() {
        return doorBounds;
    }
}