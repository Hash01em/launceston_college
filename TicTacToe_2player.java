import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;

public class TicTacToe_2player 
extends Applet implements ActionListener
{
    Button buttons[] = new Button[9];
    Button reset;
    boolean xTurn = true;
    int count;
    String player = "X";
    String winLabel = "O";
    
    public void init()
    {
        // Initializing Buttons
        for (int i = 0; i < 9; i++)
        {
            buttons[i] = new Button(" ");
            
            add(buttons[i]);
            
            buttons[i].addActionListener(this);
        }
        
        // Initializing reset button
        reset = new Button("Reset!");
        add(reset);
        reset.addActionListener(this);
        
        count = 0;
    }
    
    public void paint(Graphics g)
    {
        // Setting location of Buttons
        for (int y = 0; y < 3; y++)
        {
            for (int x = 0; x < 3; x++)
            {
                buttons[y * 3 + x].setLocation(x * 30, y * 30);
            }
        }
        reset.setLocation(120, 0);
        
        // Displaying Player turn or win text
        if (hasWon())
        {
            g.drawString(winLabel + " has WON", 200, 20);
        }
        else
        {
            if (count == 9)
            {
                g.drawString("It's a Tie!", 200, 20);
            }
            else
            {
                g.drawString("Turn: " + player, 200, 20);
            }
        }
    }
    
    // Function for checking win conditions
    private boolean hasWon()
    {
        String currChar;
        if (buttons[0].getLabel() != " ")
        {
            currChar = buttons[0].getLabel();
            if (buttons[1].getLabel() == currChar && buttons[2].getLabel() == currChar)
            {
                return true;
            }
            if (buttons[4].getLabel() == currChar && buttons[8].getLabel() == currChar)
            {
                return true;
            }
            if (buttons[3].getLabel() == currChar && buttons[6].getLabel() == currChar)
            {
                return true;
            }
        }
        if (buttons[1].getLabel() != " ")
        {
            currChar = buttons[1].getLabel();
            if (buttons[4].getLabel() == currChar && buttons[7].getLabel() == currChar)
            {
                return true;
            }
        }
        if (buttons[2].getLabel() != " ")
        {
            currChar = buttons[2].getLabel();
            if (buttons[4].getLabel() == currChar && buttons[6].getLabel() == currChar)
            {
                return true;
            }
            if (buttons[5].getLabel() == currChar && buttons[8].getLabel() == currChar)
            {
                return true;
            }
        }
        if (buttons[3].getLabel() != " ")
        {
            currChar = buttons[3].getLabel();
            if (buttons[4].getLabel() == currChar && buttons[5].getLabel() == currChar)
            {
                return true;
            }
        }
        if (buttons[6].getLabel() != " ")
        {
            currChar = buttons[6].getLabel();
            if (buttons[7].getLabel() == currChar && buttons[8].getLabel() == currChar)
            {
                return true;
            }
        }
        return false;
    }
    
    public void actionPerformed(ActionEvent e)
    {
        // Checking where the action was performed
        if (e.getSource() == reset)
        {
            for (int y = 0; y < 3; y++)
            {
                for (int x = 0; x < 3; x++)
                {
                    buttons[y * 3 + x].setLabel(" ");
                    xTurn = true;
                    player = "X";
                    winLabel = "O";
                    count = 0;
                }
            }
        }
        else if (!hasWon()) 
        {
            for (int y = 0; y < 3; y++)
            {
                for (int x = 0; x < 3; x++)
                {
                    if (e.getSource() == buttons[y * 3 + x])
                    {
                        // If the button label is empty
                        if (buttons[y * 3 + x].getLabel() == " ")
                        {
                            // Setting label
                            buttons[y * 3 + x].setLabel(player);
                            xTurn = !xTurn;
                        }
                        if (xTurn)
                        {
                            player = "X";
                            winLabel = "O";
                        }
                        else
                        {
                            player = "O";
                            winLabel = "X";
                        }
                        count++;
                        repaint();
                    }
                }
            }
        }
        repaint();
    }
}
