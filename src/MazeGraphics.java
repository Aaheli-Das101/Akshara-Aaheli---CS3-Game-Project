import java.awt.Graphics;
import java.awt.Color;
import javax.swing.*;
import java.util.*;
import java.awt.MouseInfo;

public class MazeGraphics extends JPanel implements Runnable {
    //these are instance variables
    private int rows; //size of the maze
    private int cols; //size of the maze
    private Maze maze;
    private int startX; //where tiles would start (set to 100)
    private int startY; //where tiles would start (set to 100)
    private int size; //how large the tile will be
    private Player p; //so the player can spawn in and be drawn


    public MazeGraphics() {
        size = 95; //pixels per tile
        maze = null;
        rows = 0;
        cols = 0;
        p = null;
        new Thread(this).start();
    }


    //code to draw the Brick will go here
    public void paint(Graphics window) {
        int availableWidth = getWidth() - 200;
        int availableHeight = getHeight() - 200;

        int newCols = availableWidth / size;
        int newRows = availableHeight / size;

        //window is large enough
        if (newRows <= 0 || newCols <= 0) {
            return;
        }

        //so that a new a maze is not generated every frame - constant maze
        if (maze == null || newRows != rows || newCols != cols) {

            rows = newRows;
            cols = newCols;

            maze = new Maze(rows, cols);
            maze.generate();
        }

        int mazeWidth = cols * size;
        startX = (getWidth() - mazeWidth) / 2; //center in middle
        startY = 100;

        //creating the player
        if (p == null) {
            p = new Player(this); //use maze graphics object ot make the plater

            addKeyListener(p); //let it see the keys pressed/released
            setFocusable(true);
            requestFocusInWindow();
        }

        //background
        window.setColor(Color.black);
        window.fillRect(0, 0, getWidth(), getHeight());


        //walls
        window.setColor(Color.white);
        int wall = 4;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = startX + c * size; //moving left and right and ensuring that it actually moves
                int y = startY + r * size; //moving up and down
                //if beginning at index 0 (top and left) no size added. right + bottom have size added to access the very bottom lien
                //wall is 4 pixels wide (hence the 4 in size and height)
                //the 2 comes from moving it around to be directly in the middle of that grid line (half above and half below)
                //size + 4 = 2px before cell + size cell + 2 px after cell
                //adjusted what gets moved around the most as per the wall locations
                if (maze.getGrid()[r][c].hasWall(Tile.topWall)) {
                    window.fillRect(x - wall / 2, y - wall / 2, size + wall, wall);
                }

                if (maze.getGrid()[r][c].hasWall(Tile.bottomWall)) {
                    window.fillRect(x - wall / 2, y + size - wall / 2, size + wall, wall);
                }

                if (maze.getGrid()[r][c].hasWall(Tile.rightWall)) {
                    window.fillRect(x + size - wall / 2, y - wall / 2, wall, size + wall);
                }
                if (maze.getGrid()[r][c].hasWall(Tile.leftWall)) {
                    window.fillRect(x - wall / 2, y - wall / 2, wall, size + wall);
                }

            }
            int row = -1;
            int col = -1;

            //add diamond here
            ArrayList<Integer> coordinates = new ArrayList<>();
                row = (int)(maze.getGrid().length*Math.random()+1);
                col = (int)(maze.getGrid()[0].length*Math.random()+1);

                int xco = 95*row+startX;
                int yco = 95*col+startY;

                window.setColor(Color.blue);
                window.fillRect(xco+30,yco+30,30,30);

        }

        window.setColor(Color.white);
        //draw player
        if (p != null) {
            p.draw(window);
        }
    }
    public Maze getMaze() {
        return maze;
    }
    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public int getTileSize() {
        return size;
    }



    //animation
    public void run() {
        try {
            while (true) {

                //wait 50 milliseconds before updating
                Thread.sleep(50);

                //move the player
                if (p != null) {
                    p.move();
                }

                //redraw everything
                repaint();
            }
        }
        catch (Exception e) {
        }
    }
}