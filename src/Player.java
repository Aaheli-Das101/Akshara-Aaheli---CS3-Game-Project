import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;


public class Player implements KeyListener {

    //position
    private double x;
    private double y;

    //water or Fire, True = Water. False = Fire.
    private boolean waterFire;

    //dimensions of main sprite (with regard to the tile size in case we change that later)
    private double width;
    private double height;

    //player Movement - horizontal and vertical velocities + keybinds (so i can type less)
    private double velX;
    private double velY;

    //directions moving based on key pressed
    private boolean up;
    private boolean left;
    private boolean right;

    //physics
    private double gravity;
    private boolean onGround; //player will fall if no wall down under
    private double jumpStength; //maybe might use this to calculate jumping strength (undecided for now)

    //access to maze from graphics
    private Maze maze;



    public Player() {

    }

    //need to add WASD controls here
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            left =  true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            right =  true;
        }
        if (key == KeyEvent.VK_UP) {
            up =  true;
        }

    }
    //need to add all key binds here
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

    }
    public void keyTyped(KeyEvent e) {
        //leave empty we just need pressed and released
    }

}