//TEMP CLASS TO SEE MAZE PRINTED VISUALIZED
public class MazeTest {

        public static void main(String[] args) {

            Maze maze = new Maze(6, 6);

            maze.generate();

            maze.printMaze();

            System.out.println("Solvable: " + maze.hasPath());
        }
    }
