import java.awt.*;
import javax.swing.*;
import java.util.*;
import javax.swing.ImageIcon;

public class MazeGraphics extends JPanel implements Runnable {
    //these are instance variables
    private int rows; //size of the maze
    private int cols; //size of the maze
    private Maze maze;
    private exitDoor exit;

    private int startX; //where tiles would start (set to 100)
    private int startY; //where tiles would start (set to 100)
    private int size;//how large the tile will be

    private Player p; //so the player can spawn in and be drawn
    private boolean playerVisible;

    private ArrayList<Tile> diamonds;
    private ArrayList<Tile> visitedDiamonds;
    private ImageIcon diamondSprite;
    private ImageIcon bricks;
    private ImageIcon walls;
    private ImageIcon timer;

    //timer
    private int timeLeft ;   // seconds left
    private int ticks;

    //game over screen
    private GameOver gameOver;

    //starting screen
    private start startScreen;
    private boolean gameStarted;
    private boolean selectedWaterGirl;


    public MazeGraphics() {
        size = 120; //pixels per tile
        maze = null;
        rows = 0;
        cols = 0;
        p = new Player(this);
        p.setWaterGirl(selectedWaterGirl);
        addKeyListener(p);
        setFocusable(true);
        playerVisible = true;
        diamonds = new ArrayList<>();
        visitedDiamonds = new ArrayList<>();
        diamondSprite = new ImageIcon("diamond.png");
        bricks = new ImageIcon("img.png");
        walls = new ImageIcon("wall.png");
        timer = new ImageIcon("timer.png");
        exit = null;
        timeLeft = 120;
        ticks = 0;
        gameOver = null;
        startScreen = new start();
        gameStarted = false;
        selectedWaterGirl = true;
        new Thread(this).start();
    }

    public void reset() {
        maze = null;
        exit = null;
        rows = 0;
        cols = 0;
        diamonds.clear();
        visitedDiamonds.clear();
        playerVisible = true;
        timeLeft = 120;
        ticks = 0;
        gameOver = null;
        repaint();
        requestFocusInWindow();
    }

    //code to draw the Brick will go here
    public void paint(Graphics window) {
        //start screen
        if (!gameStarted) {
            startScreen.draw(window, getWidth(), getHeight(), selectedWaterGirl);
            return;
        }

        //background
            int v = 0;
            for (int times = 0; times < 10; times++) {
                for (int col = 0; col < 10; col++) {
                    window.drawImage(bricks.getImage(), 0 + col * 256, 0 + v * 144, 256, 144, this);
                }
                v++;
            }

        if (gameOver != null)
        {
            gameOver.draw(window, getWidth(), getHeight());
            return;
        }

        int availableWidth = getWidth() - 200;
        int availableHeight = getHeight() - 200;

        int newCols = availableWidth / size;
        int newRows = availableHeight / size;

        //window is large enough
        if (newRows <= 0 || newCols <= 0) return;

        int mazeWidth = newCols * size;
        startX = (getWidth() - mazeWidth) / 2; //center in middle
        startY = 100;

        //so that a new a maze is not generated every frame - constant maze
        if (maze == null || newRows != rows || newCols != cols || exit == null) {
            rows = newRows;
            cols = newCols;
            maze = new Maze(rows, cols);
            maze.generate();

            //fill in that exit gap that used to be there
            Tile[][] grid = maze.getGrid();
            Tile exitTile = grid[rows - 1][cols - 1];
            exitTile.addWall(Tile.bottomWall);

            //add the exit door and have it open when diamonds collected
            int exitX = startX + (cols-1) * size; //get the last tile of the grid
            int exitY = startY + (rows-1) * size; //last tile y val
            exit = new exitDoor(exitX, exitY, size); //make an exit door
            p.setStartPosition();
        }

        if (exit != null && p != null) {
            exit.draw(window, p.isWaterGirl());
        }


        //walls
        int wall = 8;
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
                    window.drawImage(walls.getImage(), x - wall / 2, y - wall / 2, size + wall, wall, this);
                }

                if (maze.getGrid()[r][c].hasWall(Tile.bottomWall)) {
                    window.drawImage(walls.getImage(), x - wall / 2, y + size - wall / 2, size + wall, wall, this);
                }

                if (maze.getGrid()[r][c].hasWall(Tile.rightWall)) {
                    window.drawImage(walls.getImage(), x + size - wall / 2, y - wall / 2, wall, size + wall, this);
                }
                if (maze.getGrid()[r][c].hasWall(Tile.leftWall)) {
                    window.drawImage(walls.getImage(), x - wall / 2, y - wall / 2, wall, size + wall, this);
                }
            }
        }

        // Draw the door based on the character and whether it is open


        //diamond logic here
        if (diamonds.isEmpty()) generateDiamonds();
        //draw diamonds
        for (int a = 0; a < rows; a++) {
            for (int b = 0; b < cols; b++) {

                Tile current = maze.getGrid()[a][b];

                //check if this tile contains a diamond
                if (diamonds.contains(current)
                        && !visitedDiamonds.contains(current)) {

                    int xco = startX + b * size;
                    int yco = startY + a * size;

                    window.drawImage(diamondSprite.getImage(), xco + 30, yco + 30, 40, 40, this);
                }
            }
        }

        //draw player
        if (p != null && playerVisible) {
            p.draw(window);
        }

        //draw timer
        window.drawImage(timer.getImage(), getWidth() / 2 - 10 ,0, 250, 70, this);
        window.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        if (timeLeft > 0) {
            int min = 0;
            int sec = timeLeft;
            while (sec >= 60) {
                sec -= 60;
                min++;
            }
            String m = "" + min;
            String s = "" + sec;
            if (min < 10){
                m = "0" + min;
            }
            if (sec < 10) {
                s = "0" + sec;
            }

            window.setColor(Color.BLACK);
            window.drawString(m + ":" + s, getWidth() / 2 + 90, 27);
            window.setColor(Color.YELLOW);
            window.drawString(m + ":" + s, getWidth() / 2 + 92, 25);
        } else {
            window.drawString("Time's up!", 20, 60);
        }

    }


    public void generateDiamonds() {
        Tile[][] grid = maze.getGrid();

        //find all tiles connected to the starting tile
        boolean[][] reachable = findReachableTiles();

        while (diamonds.size() < 5) {

            int row = (int)(Math.random() * grid.length);
            int col = (int)(Math.random() * grid[0].length);

            Tile selected = grid[row][col];

            //skip the starting tile and end tile and any inaccessible squares
            if ((row == 0 && col == 0) || (row == maze.getGrid().length-1 && col == maze.getGrid()[0].length-1) || !reachable[row][col]) {
                continue;
            }

            //skip tiles that already have a diamond
            if (diamonds.contains(selected)) {
                continue;
            }
            //check surrounding tiles (no tiles in a row - at least 2 tiles from each other)
            boolean tooClose = false;

            for (Tile diamond : diamonds) {
                for (int r = 0; r < grid.length; r++) {
                    for (int c = 0; c < grid[0].length; c++) {

                        if (grid[r][c] == diamond) {

                            //check if the new diamond is adjacent
                            if (Math.abs(row - r) <= 1 &&
                                    Math.abs(col - c) <= 1) {
                                tooClose = true;
                            }
                        }
                    }
                }
            }
            //only add if it isn't next to another diamond
            if (!tooClose) {
                diamonds.add(selected);
            }
        }
    }

    //use BFS to see what tiles are reachable and can be used for the diamond locations
    public boolean[][] findReachableTiles() {

        Tile[][] grid = maze.getGrid();

        boolean[][] visited = new boolean[grid.length][grid[0].length];

        Queue<int[]> queue = new LinkedList<>();

        //start at the top-left tile
        queue.add(new int[]{0, 0});
        visited[0][0] = true;

        while (!queue.isEmpty()) {

            int[] current = queue.remove();

            int r = current[0];
            int c = current[1];

            //move UP if there is no top wall
            if (r > 0 && !grid[r][c].hasWall(Tile.topWall)
                    && !visited[r - 1][c]) {

                visited[r - 1][c] = true;
                queue.add(new int[]{r - 1, c});
            }

            //move DOWN if there is no bottom wall
            if (r < grid.length - 1
                    && !grid[r][c].hasWall(Tile.bottomWall)
                    && !visited[r + 1][c]) {

                visited[r + 1][c] = true;
                queue.add(new int[]{r + 1, c});
            }

            //move LEFT if there is no left wall
            if (c > 0 && !grid[r][c].hasWall(Tile.leftWall)
                    && !visited[r][c - 1]) {

                visited[r][c - 1] = true;
                queue.add(new int[]{r, c - 1});
            }

            //move RIGHT if there is no right wall
            if (c < grid[0].length - 1
                    && !grid[r][c].hasWall(Tile.rightWall)
                    && !visited[r][c + 1]) {

                visited[r][c + 1] = true;
                queue.add(new int[]{r, c + 1});
            }
        }

        return visited;
    }
    //check collisions between player and diamonds - disappear once collected
    public void collectEmAll() {
        Tile[][] grid = maze.getGrid();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Tile current = grid[r][c];
                if (diamonds.contains(current) && !visitedDiamonds.contains(current)) {
                    int xco = startX + c * size;
                    int yco = startY + r * size;
                    Rectangle diamond = new Rectangle(xco + 30, yco + 30, 30, 30);
                    if (p.getBounds().intersects(diamond)) visitedDiamonds.add(current);
                }
            }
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
    public boolean timeUp() {return timeLeft <= 0;}
    public boolean isGameStarted() {
        return gameStarted;
    }
    public void startGame() {
        gameStarted = true;
        reset();

        p.setWaterGirl(selectedWaterGirl);

        repaint();
        requestFocusInWindow();
    }

    public void switchCharacter() {
        selectedWaterGirl = !selectedWaterGirl;
        p.setWaterGirl(selectedWaterGirl);
        repaint();
    }

    public GameOver getGameOver() {
        return gameOver;
    }

    //start ending game - trigger end door to open
    public boolean endGame() {
        if (visitedDiamonds.size() == diamonds.size()) return true;
        else return false;
    }
    //animation
    public void run() {
        try {
            while (true) {

                //wait 50 milliseconds before updating
                Thread.sleep(50);
                ticks++;
                if (ticks == 20) {
                    timeLeft--;
                    ticks = 0;
                }

                if (gameStarted && gameOver == null) {
                    //player failed to collct all the diamonds or make it to the exit in time
                    if (timeUp() && !endGame()) gameOver = new GameOver(false);
                    else if (p != null) {
                        p.move();
                        collectEmAll();
                        if (endGame()) exit.openDoor();
                        else exit.closeDoor();
                    }
                    if (endGame() && exit != null && p != null && exit.playerEntered(p))
                    {
                        playerVisible = false;
                        gameOver = new GameOver(true);
                    }
                }


                //redraw everything
                repaint();
            }
        }
        catch (Exception e) {
        }
    }
}