import javax.swing.*;
import java.awt.*;
import java.awt.Color;
public class BankGUI extends JFrame{
//    JFrame frame = new JFrame("E Bank Portal"); // no need thus of BankGUI inherited from JFrame
    JLabel jlbHello = new JLabel("Processing.........");
    JLabel jlbH = new JLabel("Verifying.........");
    JPanel p1 = new JPanel();
    JPanel p2 = new JPanel();
    Color bg = new Color(102,100,120);
    Font f1 = new Font("SansSerif",Font.BOLD,10);

    public BankGUI(){
//        setLayout(new FlowLayout(FlowLayout.CENTER,10,20));
//        setLayout(new GridLayout(3,2,10,30));
//        setLayout(new BorderLayout(10,15));

        jlbH.setFont(f1);

        p1.setBackground(Color.blue);
//        p1.setForeground(Color.red); no changes for panel , frames and things only for component text changes like things
        p1.setLayout(new GridLayout(4,3,10,10));

        for (int i = 1;i <= 10;i++ ){

            p1.add(new JButton(""+i));

        }

        p1.add(new JButton("0"));
        p1.add(new JButton("Start"));
        p1.add(new JButton("Stop"));

        p2.setLayout(new BorderLayout(10,10));

        p2.add(new JTextField("Enter the code"),BorderLayout.NORTH);
        p2.add(p1,BorderLayout.CENTER);
        p2.add(new Button("Verify"),BorderLayout.WEST);



        setSize(400,400);
        setTitle("E Bank Portal");
//        add(jlbHello,BorderLayout.CENTER);
//        add(jlbH,BorderLayout.WEST);
        add(p2);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}

