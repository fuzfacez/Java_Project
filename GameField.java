//        ____________________________________________________________________________________________
//       |                                                                                            |
//       |                                                                                            |
//       |         U 21 10 188                    U 21 10 192                                         |
//       |         ALEKSANDR                      ULUGBEK                                             |
//       |                                                                                            |
//       |                                                                                            |
//       |                        U 21 10 196                          U 21 10 197                    |
//       |                       SERGEY                                MATIN                          |
//       |                                                                                            |
//       |                                                                                            |
//       |                                                                                            |
//       |                                                                                            |
//       |____________________________________________________________________________________________|



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class GameField extends JPanel implements ActionListener {

    /*game parameters*/
    private final int SIZE = 320; /*14 foods will be*/
    private final int DOT_SIZE = 16; /*snake and food 16 picsels*/
    private final int ALL_DOTS = 320;
    private Image dot;
    private Image apple;
    /*position of apple*/
    private int appleX;
    private int appleY;

    private int counter;

    /*to keep position of Snake*/
    private int [] x = new int [ALL_DOTS];
    private int [] y = new int [ALL_DOTS];

    /*size of Snake*/
    private int dots;

    /*timer*/
    private Timer timer;

    /*current direction of Snake*/
    private boolean left = false;
    private boolean right = true;
    private boolean up = false;
    private boolean down = false;

/*state of the game */
    private boolean inGame = true;
    /*main function where we run other functions*/
    public GameField()
    {
        setBackground(Color.orange);
        loadImage();
        initGame();
        addKeyListener(new FieldKeyListener());
        setFocusable(true); /*when typing, connected to Gamefield*/

    }
    /*start the game*/
    public void initGame() {


            dots = 2; /*snake initial*/
            for (int i = 0; i < dots; i++) {
                /*initial position of Snake*/
                x[i] = 48 - i * DOT_SIZE;
                y[i] = 48;
            }
            /*timer here is like the speed of the Snake*/


                timer = new Timer(250, this);
                timer.start();


            createApple();

    }


    public void createApple()
    {
        /*randomly from 0 to 19 different places where apple can be generated*/

        appleX = new Random().nextInt(20)* DOT_SIZE;
        appleY = new Random().nextInt(20)* DOT_SIZE;
    }
    public void loadImage()
    {
        ImageIcon iia = new ImageIcon( "apple.png");
        apple = iia.getImage();
        ImageIcon iid = new ImageIcon("skullmad.png");
        dot = iid.getImage();
    }
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        if (inGame)
        {
            g.drawImage(apple,appleX,appleY,this);
            for (int i = 0; i < dots; i++) {
            g.setColor(Color.GREEN);
            g.fillRect(x[i], y[i], DOT_SIZE, DOT_SIZE); // тело змейки
            }

            g.setColor(Color.RED);
            g.fillRect(appleX, appleY, DOT_SIZE, DOT_SIZE); // яблоко
        }
        else
        {
            String str = "Game Over";
int  score = dots -2;
String str2 = " Your Score is " + score;
 Font fnt = new Font("ALGERIAN", Font.BOLD, 70);
            g.setColor (Color.BLACK);

            g.drawString(str,SIZE/2,SIZE/2);
            g.drawString(str2, SIZE/3, SIZE/3);

        }


    }
    public void move ()
    {
        for (int i = dots; i>0; i--)
        {
            x[i]= x[i-1];
            y[i]= y[i-1];
        }
        /*for head*/
        if (left) {
            x[0] -= DOT_SIZE;
        }
        if (right) {
            x[0] += DOT_SIZE;
        }
        if (up) {
            y[0] -= DOT_SIZE;
        }
        if (down) {
            y[0] += DOT_SIZE;
        }
    }
    public void checkApple()
    {
        if (x[0] == appleX && y[0] == appleY)
        {
            dots++;
            createApple();
            if (dots > 5 && dots < 10) {
            timer = new Timer(220, this);
            timer.start();
        } else if (dots > 9 && dots < 16) {
            timer = new Timer(200, this);
            timer.start();
        } else if (dots > 15 && dots < 21) {
            timer = new Timer(170, this);
            timer.start();
        } else if (dots > 20 && dots < 26) {
            timer = new Timer(140, this);
            timer.start();
        } else if (dots > 25 && dots < 31) {
            timer = new Timer(110, this);
            timer.start();
        }
        }
    }
    public void checkCollisions()
    {
    /*snake hit snake*/
    for (int i = dots; i>0;i--)
    {
        if (i>4 && x[0]==x[i] && y[0] == y[i])
        {
            inGame = false;
        }
    }
    /*snake -> borders*/
    if (x[0]>SIZE)
    {
        inGame = false;
    }
    if (x[0]<0)
    {
        inGame = false;
    }
    if (y[0]>SIZE)
    {
        inGame = false;
    }
    if (y[0]<0)
    {
        inGame = false;
    }


}

    /*this is the method that will be performed when timer will be refredhed wach 250 ms*/
    public void actionPerformed (ActionEvent e)
    {
        if (inGame)
        {
            /*hitting the wall*/
            checkCollisions();
            /*whether the Snake cought the appple or not
            * if yes add dot of the Snake and generate new apple*/
            checkApple();
            /*move Snake*/
            move();

        }
        /*method that repaint all components in Swing
       */
        repaint();
    }
 /*keybord pushing*/
    class FieldKeyListener extends KeyAdapter
 {

        public void keyPressed (KeyEvent e)
        {
            super.keyPressed(e);

            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT && !right)
            {
                left = true;
                up = false;
                down = false;
            }
            if (key == KeyEvent.VK_RIGHT && !left)
            {
                right = true;
                up = false;
                down = false;
            }
            if (key == KeyEvent.VK_UP && !down)
            {
                left = false;
                up = true;
                right = false;
            }
            if (key == KeyEvent.VK_DOWN && !up)
            {
                left = false;
                down = true;
                right = false;
            }

        }
 }

}





















