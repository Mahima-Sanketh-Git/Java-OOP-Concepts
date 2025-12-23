import javax.swing.*;
import javax.swing.table.TableModel;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
public class PaymentTable extends JFrame{
    private final String[] column = {"Date","Balance","Bonus"};
    private final Object[] [] data = {{"3","3r3","32"},{"3r","3","23r"},{"32r","r","2"},{"r","f","h"}};
    JTable table = new JTable();
    TableModel model = new DefaultTableModel(data,column);
    JScrollPane tablePane = new JScrollPane(table);
    PaymentTable(){
        table.setModel(model);
        table.setGridColor(Color.black);
        setSize(400,400);
        setTitle("Table Model");
        add(tablePane);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
