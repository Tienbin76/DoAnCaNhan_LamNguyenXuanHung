package bida.model;

import bida.model.MenuItem;
import bida.model.MenuItem;
import bida.model.MenuItem;
import bida.model.Order;
import bida.model.Order;
import bida.model.Order;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OrderDialog extends JDialog {
    private JComboBox<MenuItem> comboMenu;
    private JTextField txtQuantity;
    private JButton btnOK, btnCancel;

    private Order createdOrder;

    public OrderDialog(Frame parent) {
        super(parent, "Chọn món", true);
        setSize(300, 200);
        setLocationRelativeTo(parent);

        // Sample menu items
        MenuItem[] menu = {
            new MenuItem("M1", "Cafe sữa", 25000, "Drink"),
            new MenuItem("M2", "Trà đào", 30000, "Drink"),
            new MenuItem("M3", "Coca Cola", 20000, "Drink"),
            new MenuItem("M4", "Mì xào bò", 45000, "Food")
        };

        comboMenu = new JComboBox<>(menu);
        txtQuantity = new JTextField("1", 5);

        btnOK = new JButton("OK");
        btnCancel = new JButton("Hủy");

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Chọn món:"));
        panel.add(comboMenu);
        panel.add(new JLabel("Số lượng:"));
        panel.add(txtQuantity);
        panel.add(btnOK);
        panel.add(btnCancel);

        add(panel);

        // Xử lý nút OK
        btnOK.addActionListener(e -> {
            MenuItem item = (MenuItem) comboMenu.getSelectedItem();
            int qty = Integer.parseInt(txtQuantity.getText());
            createdOrder = new Order(item.getName(), qty, item.getPrice(), item.getType());
            dispose();
        });

        // Xử lý nút Hủy
        btnCancel.addActionListener(e -> {
            createdOrder = null;
            dispose();
        });
    }

    public Order getCreatedOrder() {
        return createdOrder;
    }
}
