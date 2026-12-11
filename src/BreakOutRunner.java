import javax.swing.*;
import java.util.Timer;
import java.util.TimerTask;

class BreakOutRunner extends JFrame
{
	private static final int WIDTH = 1920;
	private static final int HEIGHT = 1200;

	public BreakOutRunner()
	{
		super("Platformer Game <3");
		setSize(WIDTH,HEIGHT);

		//use the ClassTester to test your classes
		//before you start to write the full game
		MazeGraphics m = new  MazeGraphics();
		getContentPane().add(m);

		//uncomment this when ready to start
		//building the game
		//getContentPane().add( new BreakOut() );
				
		setVisible(true);
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static void main( String args[] )
	{
		BreakOutRunner run = new BreakOutRunner();
	}
}