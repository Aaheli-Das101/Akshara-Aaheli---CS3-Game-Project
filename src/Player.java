import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Player extends JPanel implements KeyListener {

    //position
    private double x;
    private double y;

    //water or Fire, True = Water. False = Fire.
    private boolean waterGirl;
    private ImageIcon girl;
    private ImageIcon boy;

    //dimensions of main sprite (with regard to the tile size in case we change that later)
    private double width;
    private double height;

    //player Movement - horizontal and vertical velocities + keybinds (so i can type less)
    private double xspeed;
    private double velY;

    //movement
    private double horizVelo;

    //physics
    private double gravity;
    private boolean onGround; //player will fall if no wall down under
    private double jumpStrength;

    //access to maze from graphics
    private MazeGraphics maze;




    public Player(MazeGraphics m) {
        maze = m;
        waterGirl = true;

        xspeed = 20; //may need to play around with these numbers
        velY = 10; //changed with gravty adn jumping
        horizVelo = 0; //because it is initially at rest

        gravity = 0.5;
        onGround = true;
        jumpStrength = -25;

        width = 50; //of sprite not tile
        height = 50;

        x = maze.getStartX() + 30;
        y = maze.getStartY() + 30;


        girl = new ImageIcon("watergirl.png");
        boy = new ImageIcon("fireboy.png");
    }

    //Key Listener Stuff here
    // NEED TO ADD THE ENTER + ACTIVATION STUFF TO START GAME WHEN SCREEN IS MADE
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (!maze.isGameStarted()) {

            if (key == KeyEvent.VK_E) {
                maze.switchCharacter();
            }

            if (key == KeyEvent.VK_ENTER) {
                maze.startGame();
            }

            return;
        }
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) {
            horizVelo = -xspeed;
        }
        if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) {
            horizVelo = +xspeed;
        }
        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_W) {
            jump();
        }


        if(maze.getGameOver() != null && key == KeyEvent.VK_ENTER){
            maze.reset();
        }

    }
    //need to add all key binds here
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A || key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) {
            horizVelo = 0;
        }
    }

    public void keyTyped(KeyEvent e) {} //leave empty

    public void setStartPosition() {
        x = maze.getStartX() + 30;
        y = maze.getStartY() + 30;
        velY = 0;
        horizVelo = 0;
        onGround = true;
    }

    //please don't noclip through a wall method
    public boolean hitsWall(double px, double py) {
        Tile[][] grid = maze.getMaze().getGrid();
        //create a rectangle representing the player
        Rectangle player = new Rectangle((int)px, (int)py, (int)width, (int)height);
        int wall = 4;
        //check every tile for the walls and checks if the sprite is going to accidentally bump into the wall
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                int tileX = maze.getStartX() + c * maze.getTileSize();
                int tileY = maze.getStartY() + r * maze.getTileSize();
                //top wall
                if (grid[r][c].hasWall(Tile.topWall)) {
                    Rectangle top = new Rectangle(tileX - wall / 2, tileY - wall / 2, maze.getTileSize() + wall, wall);
                    if (player.intersects(top)) return true;
                }
                //bottom wall
                if (grid[r][c].hasWall(Tile.bottomWall)) {
                    Rectangle bottom = new Rectangle(tileX - wall / 2, tileY + maze.getTileSize() - wall / 2, maze.getTileSize() + wall, wall);
                    if (player.intersects(bottom)) return true;
                }
                //left wall
                if (grid[r][c].hasWall(Tile.leftWall)) {
                    Rectangle leftWall = new Rectangle(tileX - wall / 2, tileY - wall / 2, wall, maze.getTileSize() + wall);
                    if (player.intersects(leftWall)) return true;
                }

                //right wall
                if (grid[r][c].hasWall(Tile.rightWall)) {
                    Rectangle rightWall = new Rectangle(tileX + maze.getTileSize() - wall / 2, tileY - wall / 2, wall, maze.getTileSize() + wall);
                    if (player.intersects(rightWall)) return true;
                }
            }
        }
        return false;
    }

    //fall if gap method
    public void checkGround(double oldX, double oldY) {
        //save the player's intended new position
        double newX = x;
        double newY = y;

        //reset player to previous position
        x = oldX;
        y = oldY;

        //check horizontal movement first
        if (!hitsWall(newX, oldY)) {
            x = newX;
        }
        else {
            //stop horizontal movement when hitting a wall
            horizVelo = 0;
        }

        //check vertical movement
        if (!hitsWall(x, newY)) {
            y = newY;
            onGround = false;
        }

        else {
            //stop at the wall
            y = oldY;

            if (newY < oldY) {
                //hit the ceiling while jumping: bounce downward
                velY = -velY;
                onGround = false;
            }
            else {
                //hit the floor or platform: land
                velY = 0;
                onGround = true;
            }
        }
    }

    //move it method
    public void move() {

        //save previous position
        double oldX = x;
        double oldY = y;

        //horizontal movement
        x += horizVelo;

        //apply gravity
        velY += gravity;
        y += velY;

        //check all wall collisions
        checkGround(oldX, oldY);
    }

    //jump method
    public void jump() {

        //only jump if standing on a surface
        if (onGround) {
            velY = jumpStrength;
            onGround = false;
        }
    }


    public void draw(Graphics window) {

        if (waterGirl) {
            window.drawImage(girl.getImage(), (int)x, (int)y, (int)width, (int)height, this);
        }
        else {
            window.drawImage(boy.getImage(), (int)x, (int)y, (int)width, (int)height, this);
        }


    }

    //getting player hitbox
    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, (int)width, (int)height);
    }
    public boolean isWaterGirl() {
        return waterGirl;
    }
    public void setWaterGirl(boolean selected) {
        waterGirl = selected;
    }
}