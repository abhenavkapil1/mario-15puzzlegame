//Name: Abhenav Kapil 712992
//Date: June 15, 2024
//Purpose: To Create a Super Mario Theme 15 Puzzle Game
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.applet.Applet;
import java.applet.AudioClip;
public class KapilAbhenav15 extends Applet implements ActionListener
{
    //For screens
    Panel p_card;
    Panel card1, card2, card3, card4;
    CardLayout cdLayout = new CardLayout ();

    //Music
    AudioClip soundFile;

    //Game screen's grid
    int row = 4;
    int col = 4;
    int lvl = 1; //levels

    //used for movement - last position
    int last = -1;

    //Base or Starting level
    int board[] [] = {{1, 3, 5, 7},
	    {8, 10, 12, 9},
	    {6, 0, 14, 11},
	    {4, 2, 15, 13}};

    //Completed Win - not a level
    int done[] [] = {{1, 2, 3, 4},
	    {5, 6, 7, 8},
	    {9, 10, 11, 12},
	    {0, 13, 14, 15}};
    //lvl1
    int level1[] [] = {{4, 5, 6, 7},
	    {3, 2, 1, 8},
	    {14, 15, 0, 9},
	    {13, 12, 11, 10}};
    //lvl2
    int level2[] [] = {{0, 12, 8, 4},
	    {15, 11, 7, 3},
	    {14, 10, 6, 2},
	    {13, 9, 5, 1}};
    //lvl3
    int level3[] [] = {{7, 4, 2, 1},
	    {11, 8, 5, 3},
	    {14, 12, 9, 6},
	    {0, 15, 13, 10}};
    //lvl4
    int level4[] [] = {{7, 11, 14, 0},
	    {4, 8, 12, 15},
	    {2, 5, 9, 13},
	    {1, 3, 6, 10}};
    //lvl5 - hardest one
    int level5[] [] = {{10, 9, 8, 7},
	    {11, 0, 15, 6},
	    {12, 13, 14, 3},
	    {1, 2, 3, 4}};

    //Game Screen
    JLabel turnpic;
    int levelCount = 6;

    //Settings
    JTextField choice, name, first;

    //Formatting
    Color backgroundColour = (new Color (12, 105, 128));
    Color buttonColour = (new Color (111, 21, 200));
    Color buttonText = Color.white;
    Color titleColour = Color.white;
    Font titleFont = new Font ("Bungee", Font.BOLD, 30);
    Font promptFont = new Font ("Colonna MT", Font.PLAIN, 20);
    Font buttonFont = new Font ("Bungee", Font.PLAIN, 20);
    Dimension boardSquare = new Dimension (96, 96);

    //pictures
    JButton pics[] = new JButton [row * col];
    int sqDimension = 87;
    String picStart = "c";
    String picFileType = ".png";

    //Init method
    public void init ()
    {
	p_card = new Panel ();
	p_card.setLayout (cdLayout);
	//calling
	opening ();
	instructions ();
	settings ();
	gameScreen ();
	//formatting
	resize (500, 510);
	setLayout (new BorderLayout ());
	add ("Center", p_card);
	//loading music
	soundFile = getAudioClip (getCodeBase (), "newsongsk.wav");
	//Playing it on loop
	soundFile.loop ();
    }


    //Opening Screen
    public void opening ()
    {
	card1 = new Panel ();
	card1.setBackground (new Color (130, 69, 255));

	//Opening Screen as a button going to the next screen
	JButton next = new JButton (createImageIcon ("openingscreen15.png"));
	next.setActionCommand ("s2");
	next.addActionListener (this);

	card1.add (next);
	p_card.add ("1", card1);
    }


    //Instructions Screen
    public void instructions ()
    {
	card2 = new Panel ();
	card2.setBackground (backgroundColour);
	//Instructions
	JButton title = new JButton (createImageIcon ("instructions.png"));
	title.setFont (titleFont);
	title.setForeground (titleColour);
	title.setActionCommand ("s4");
	title.addActionListener (this);
	Panel p = new Panel ();

	card2.add (title);
	card2.add (p);
	p_card.add ("2", card2);
    }


    //Settings Screen
    public void settings ()
    {
	//settings image
	card3 = new Panel ();
	card3.setBackground (backgroundColour);
	JButton title = new JButton (createImageIcon ("settings.png"));
	title.setForeground (titleColour);
	title.setPreferredSize (new Dimension (450, 450));

	//Button to go back to game screen
	JButton entrance = new JButton ("BACK TO THE GAME");
	entrance.setActionCommand ("s4");
	entrance.addActionListener (this);
	entrance.setFont (buttonFont);
	entrance.setPreferredSize (new Dimension (300, 40));
	entrance.setBackground (buttonColour);
	entrance.setForeground (buttonText);
	//calling
	card3.add (title);
	card3.add (entrance);
	p_card.add ("3", card3);
    }


    //Game Screen
    public void gameScreen ()
    {
	card4 = new Panel ();
	card4.setBackground (backgroundColour);
	//Game title
	JLabel title = new JLabel (createImageIcon ("gametitle.png"));
	title.setForeground (titleColour);
	title.setPreferredSize (new Dimension (500, 45));
	Panel p2 = new Panel ();
	//gridsetup
	Panel grid = new Panel (new GridLayout (row, col));
	int m = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		pics [m] = new JButton (createImageIcon (picStart + board [i] [j] + picFileType));
		pics [m].setPreferredSize (new Dimension (sqDimension, sqDimension));
		pics [m].setActionCommand (m + "");
		pics [m].addActionListener (this);
		pics [m].setBorder (null);
		grid.add (pics [m]);
		m++;
	    }
	}
	add (grid);
	//Widgets for game screen
	Panel p3 = new Panel ();

	//reset button
	JButton reset = new JButton ("Restart");
	reset.addActionListener (this);
	reset.setActionCommand ("reset");
	reset.setPreferredSize (new Dimension (100, 30));
	reset.setBackground (buttonColour);
	reset.setForeground (buttonText);
	p3.add (reset);

	//instructions button
	JButton instruct = new JButton ("Instructions");
	instruct.addActionListener (this);
	instruct.setActionCommand ("instruct");
	instruct.setPreferredSize (new Dimension (120, 30));
	instruct.setBackground (buttonColour);
	instruct.setForeground (buttonText);
	p3.add (instruct);

	//settings button
	JButton settings = new JButton ("Settings");
	settings.addActionListener (this);
	settings.setActionCommand ("settings");
	settings.setPreferredSize (new Dimension (100, 30));
	settings.setBackground (buttonColour);
	settings.setForeground (buttonText);
	p3.add (settings);

	//Next level button
	JButton next = new JButton ("NEXT LEVEL");
	next.setBackground (new Color (37, 37, 37));
	next.setForeground (new Color (255, 255, 255));
	next.setPreferredSize (new Dimension (110, 30));
	next.addActionListener (this);
	next.setActionCommand ("next");
	p3.add (next);

	//Previous level button
	JButton previous = new JButton ("LAST LEVEL");
	previous.setBackground (new Color (37, 37, 37));
	previous.setForeground (new Color (255, 255, 255));
	previous.setPreferredSize (new Dimension (110, 30));
	previous.addActionListener (this);
	previous.setActionCommand ("previous");
	p3.add (previous);

	//quit button - progress WILL BE SAVED - if it's not fully closed
	JButton quit = new JButton ("Quit");
	quit.addActionListener (this);
	quit.setActionCommand ("s1");
	quit.setPreferredSize (new Dimension (100, 30));
	quit.setBackground (buttonColour);
	quit.setForeground (buttonText);
	quit.setForeground (Color.WHITE);
	quit.setFocusPainted (false);
	quit.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	p3.add (settings);

	//calling
	card4.add (title);
	card4.add (p2);
	card4.add (grid);
	card4.add (p3);

	//Buttons Formatting
	Panel dir = new Panel (new GridLayout (2, 3));
	JLabel filler = new JLabel ("");
	JLabel filler2 = new JLabel ("");
	dir.add (reset);
	dir.add (instruct);
	dir.add (settings);
	//more calling
	dir.add (previous);
	dir.add (quit);
	dir.add (next);
	card4.add (dir);

	p_card.add ("4", card4);
    }


    //CanGoLeft Check
    public boolean canGoLeft (int last, int n)
    {
	int startX = last / col;
	int startY = last % col;
	int endX = n / col;
	int endY = n % col;
	//edge guard
	if (startX == endX && startY - 1 == endY)
	    return true;
	else
	    return false;
    }


    //CanGoRight Check
    public boolean canGoRight (int last, int n)
    {
	int startX = last / col;
	int startY = last % col;
	int endX = n / col;
	int endY = n % col;
	//edge guard
	if (startX == endX && startY + 1 == endY)
	    return true;
	else
	    return false;
    }


    //CanGoUp Check
    public boolean canGoUp (int last, int n)
    {
	int startX = last / col;
	int startY = last % col;
	int endX = n / col;
	int endY = n % col;
	//edge guard
	if (startX - 1 == endX && startY == endY)
	    return true;
	else
	    return false;
    }


    //CanGoDown Check
    public boolean canGoDown (int last, int n)
    {
	int startX = last / col;
	int startY = last % col;
	int endX = n / col;
	int endY = n % col;
	//edge guard
	if (startX + 1 == endX && startY == endY)
	    return true;
	else
	    return false;
    }


    //Clicking the grid buttons method
    public void gridButtonClick (int pos)
    {
	if (last == -1)
	{
	    //click 1
	    last = pos;
	}
	else
	{
	    //click 2
	    if (isValid (pos, last))
	    {
		int curX = pos / col;
		int curY = pos % col;
		int lastX = last / col;
		int lastY = last % col;
		int temp = board [lastX] [lastY];
		board [lastX] [lastY] = board [curX] [curY];
		board [curX] [curY] = temp;
		redraw ();
	    }
	    else //Message to the player if an invalid move is made
		JOptionPane.showMessageDialog (null,
			"You can't make this move! /n Try again!", "!!!",
			JOptionPane.INFORMATION_MESSAGE);
	}
	last = -1;
	if (win ()) //Message if you win
	{
	    JOptionPane.showMessageDialog (null,
		    "You WIN!", "WIN",
		    JOptionPane.INFORMATION_MESSAGE);
	}
    }


    //Win method
    public boolean win ()
    {
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		if (board [i] [j] != done [i] [j])
		    return false; //If two are same in one position
	    }
	}
	return true;
    }


    //isValid method
    public boolean isValid (int pos, int last)
    {
	int curX = pos / col;
	int curY = pos % col;
	int lastX = pos / col;
	int lastY = pos % col;
	//Check to see if one of them is blank
	if (board [curX] [curY] != 0 && board [lastX] [lastY] != 0)
	    return false;
	//Check if they're neighbours
	else if (curX - 1 == lastX && curY == lastY)
	    return true;
	else if (curX + 1 == lastX && curY == lastY)
	    return true;
	else if (curX == lastX && curY - 1 == lastY)
	    return true;
	else if (curX == lastX && curY + 1 == lastY)
	    return true;
	else //Other conditions
	    return false;
    }


    //Swap Method
    public void swap (int last, int n)
    {
	int startX = last / col;
	int startY = last % col;
	int endX = n / col;
	int endY = n % col;
	int temp = board [startX] [startY];
	board [startX] [startY] = board [endX] [endY];
	board [endX] [endY] = temp;
    }


    //next level
    public void increaseLevel ()
    {
	lvl++;
	if (lvl > 4)
	    lvl = 1;
	if (lvl == 1)
	    copyOver (board, level1);
	else if (lvl == 2)
	    copyOver (board, level2);
	else if (lvl == 3)
	    copyOver (board, level3);
	else if (lvl == 4)
	    copyOver (board, level4);
	else if (lvl == 5)
	    copyOver (board, level5);
    }


    //previous level
    public void decreaseLevel ()
    {
	lvl--;
	if (lvl > 4)
	    lvl = 1;
	if (lvl == 1)
	    copyOver (board, level1);
	else if (lvl == 2)
	    copyOver (board, level2);
	else if (lvl == 3)
	    copyOver (board, level3);
	else if (lvl == 4)
	    copyOver (board, level4);
	else if (lvl == 5)
	    copyOver (board, level5);
    }


    //Reset method - all 4 lvls, copyOver
    public void reset ()
    {
	if (lvl == 1)
	    copyOver (board, level1);
	else if (lvl == 2)
	    copyOver (board, level2);
	else if (lvl == 3)
	    copyOver (board, level3);
	else if (lvl == 4)
	    copyOver (board, level4);
    }


    //CopyOver method
    public void copyOver (int a[] [], int b[] [])
    {
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [i] [j] = b [i] [j];
	    }
	}
    }


    //Redrawing grid method
    public void redraw ()
    {
	int m = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		//numbers with sepcific pictures
		if (board [i] [j] == 1) 
		    pics [m].setIcon (createImageIcon ("c1.png"));
		else if (board [i] [j] == 2)
		    pics [m].setIcon (createImageIcon ("c2.png"));
		else if (board [i] [j] == 3)
		    pics [m].setIcon (createImageIcon ("c3.png"));
		else if (board [i] [j] == 4)
		    pics [m].setIcon (createImageIcon ("c4.png"));
		else if (board [i] [j] == 5)
		    pics [m].setIcon (createImageIcon ("c5.png"));
		else if (board [i] [j] == 6)
		    pics [m].setIcon (createImageIcon ("c6.png"));
		else if (board [i] [j] == 7)
		    pics [m].setIcon (createImageIcon ("c7.png"));
		else if (board [i] [j] == 8)
		    pics [m].setIcon (createImageIcon ("c8.png"));
		else if (board [i] [j] == 9)
		    pics [m].setIcon (createImageIcon ("c9.png"));
		else if (board [i] [j] == 10)
		    pics [m].setIcon (createImageIcon ("c10.png"));
		else if (board [i] [j] == 11)
		    pics [m].setIcon (createImageIcon ("c11.png"));
		else if (board [i] [j] == 12)
		    pics [m].setIcon (createImageIcon ("c12.png"));
		else if (board [i] [j] == 13)
		    pics [m].setIcon (createImageIcon ("c13.png"));
		else if (board [i] [j] == 14)
		    pics [m].setIcon (createImageIcon ("c14.png"));
		else if (board [i] [j] == 15)
		    pics [m].setIcon (createImageIcon ("c15.png"));
		else
		    pics [m].setIcon (createImageIcon ("c0.png"));

		m++;
	    }
	}
    }


    //ActionPerformed
    public void actionPerformed (ActionEvent e)
    { //Screens
	if (e.getActionCommand ().equals ("s1"))
	    cdLayout.show (p_card, "1");
	else if (e.getActionCommand ().equals ("s2"))
	    cdLayout.show (p_card, "2");
	else if (e.getActionCommand ().equals ("s3"))
	    cdLayout.show (p_card, "3");
	else if (e.getActionCommand ().equals ("s4"))
	    cdLayout.show (p_card, "4");

	//Reset AP
	else if (e.getActionCommand ().equals ("reset"))
	{
	    reset ();
	    redraw ();
	}
	//Settings AP
	else if (e.getActionCommand ().equals ("settings"))
	{
	    cdLayout.show (p_card, "3");
	}
	//Instructions AP
	else if (e.getActionCommand ().equals ("instruct"))
	{
	    cdLayout.show (p_card, "2");
	} //next level AP
	else if (e.getActionCommand ().equals ("next"))
	{
	    increaseLevel ();
	    redraw ();
	} //previous level AP
	else if (e.getActionCommand ().equals ("previous"))
	{
	    decreaseLevel ();
	    redraw ();
	}
	//Test if they can go left right up or down
	else
	{
	    int n = Integer.parseInt (e.getActionCommand ());
	    if (last == -1)
	    {
		last = n;
	    }
	    else
	    { //Here:
		if (canGoLeft (last, n))
		    swap (last, n);
		else if (canGoRight (last, n))
		    swap (last, n);
		else if (canGoUp (last, n))
		    swap (last, n);
		else if (canGoDown (last, n))

		    last = -1;
		redraw ();
	    }

	    redraw ();

	    int x = n / col;
	    int y = n % col;

	}
    }


    //Image generating
    protected static ImageIcon createImageIcon (String path)
    {
	java.net.URL imgURL = KapilAbhenav15.class.getResource (path);
	if (imgURL != null)
	{
	    return new ImageIcon (imgURL);
	}


	else
	{
	    System.err.println ("Couldn't find file: " + path);
	    return null;
	}
    }


    //stop the music at the end
    public void stop ()
    {
	if (soundFile != null)
	    soundFile.stop ();
    }
}

//End Code
