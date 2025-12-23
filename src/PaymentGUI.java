import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaymentGUI extends JFrame{
  private JButton button;
  private JLabel label;
  private JTextField input;
  private JPasswordField password;

    SimpleEventListener listener =  new SimpleEventListener();
    EventHandler handler = new EventHandler();
    MouseHandler mouseHandler = new MouseHandler();
    public PaymentGUI(){
        setLayout(new BorderLayout(10,30));
        button = new JButton("Pay Now");
        label = new JLabel("Loading.....");
        input = new JTextField(10);
        password = new JPasswordField(10);
        input.addActionListener(handler);
        password.addActionListener(handler);
        button.addActionListener(listener);
        button.addMouseListener(mouseHandler);
        add(button,BorderLayout.CENTER);
        add(label,BorderLayout.NORTH);
        add(input,BorderLayout.SOUTH);
        add(password,BorderLayout.WEST);
        setSize(400,400);
        setTitle("Transaction Portal");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public class SimpleEventListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e){
            label.setText("Hello world!");
        }


    }

    public class EventHandler implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent event){
            String text = "";
            if(event.getSource() == input){
                text = String.format("input : %s", event.getActionCommand());
                System.out.println(text);
            }

            if(event.getSource() == password){
                text = String.format("password : %s",new String(password.getPassword()));
                System.out.println(text);

            }
            JOptionPane.showMessageDialog(null,text);
        }
    }


    public class MouseHandler implements MouseListener, MouseMotionListener {
        @Override
        public void mouseClicked(MouseEvent e) {
          button.setBackground(Color.red);
        }

        @Override
        public void mousePressed(MouseEvent e) {
            button.setBackground(Color.green);

        }

        @Override
        public void mouseReleased(MouseEvent e) {
            button.setBackground(Color.pink);

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {
//            button.setBackground(Color.blue);

        }

        @Override
        public void mouseDragged(MouseEvent e) {

        }

        @Override
        public void mouseMoved(MouseEvent e) {

        }
    }


}


