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

public class MainWindow extends JFrame  {

    /*main characteristics of JFrame class*/
    public MainWindow(){
        setTitle("Snake");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(400,400);

        setLocation(400,400);
        add(new GameField());
        setVisible(true);
    }

    public static void main(String[] args)
    {
        MainWindow mw= new MainWindow();
    }
}
