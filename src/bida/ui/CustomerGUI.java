package bida.ui;

import bida.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class CustomerGUI extends JFrame {

    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<table> tables = new ArrayList<>();
    private ArrayList<MenuItem> menu = new ArrayList<>();

    private JTextField txtId;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnSignUp, btnOrderBida, btnOrderFood;
    private JTable tableBida, tableMenu, tableOrder;
    private DefaultTableModel modelBida, modelMenu, modelOrder;

    private Customer currentCustomer = null;

    public CustomerGUI(){
        setTitle("Quán Bida - Khách hàng");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Login
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20,20,50,25);
        add(lblId);
        txtId = new JTextField();
        txtId.setBounds(70,20,150,25);
        add(txtId);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(20,50,70,25);
        add(lblPass);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(90,50,150,25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(70,80,80,25);
        add(btnLogin);

        btnSignUp = new JButton("Sign Up");
        btnSignUp.setBounds(160,80,90,25);
        add(btnSignUp);

        // Bàn Bida
        modelBida = new DefaultTableModel(new String[]{"Bàn số","Trạng thái"},0);
        tableBida = new JTable(modelBida);
        JScrollPane scrollBida = new JScrollPane(tableBida);
        scrollBida.setBounds(20,120,200,200);
        add(scrollBida);

        btnOrderBida = new JButton("Đặt bàn");
        btnOrderBida.setBounds(70,330,100,25);
        add(btnOrderBida);

        // Menu
        modelMenu = new DefaultTableModel(new String[]{"Món","Loại","Giá"},0);
        tableMenu = new JTable(modelMenu);
        JScrollPane scrollMenu = new JScrollPane(tableMenu);
        scrollMenu.setBounds(250,120,250,200);
        add(scrollMenu);

        btnOrderFood = new JButton("Đặt món");
        btnOrderFood.setBounds(320,330,100,25);
        add(btnOrderFood);

        // Lịch sử order
        modelOrder = new DefaultTableModel(new String[]{"Item","Số lượng","Giá","Loại"},0);
        tableOrder = new JTable(modelOrder);
        JScrollPane scrollOrder = new JScrollPane(tableOrder);
        scrollOrder.setBounds(520,120,250,200);
        add(scrollOrder);

        initData();

        btnLogin.addActionListener(e -> login());
        btnSignUp.addActionListener(e -> signUp());
        btnOrderBida.addActionListener(e -> orderBida());
        btnOrderFood.addActionListener(e -> orderFood());
    }

    private void initData(){
        // Khách hàng mẫu
        customers.add(new Customer("C001","Lam","0123456789","lam@gmail.com","123"));
        customers.add(new Customer("C002","An","0987654321","an@gmail.com","123"));

        // Bàn Bida
        for(int i=1;i<=5;i++){
            tables.add(new table("B"+i));
            modelBida.addRow(new Object[]{"B"+i,"Trống"});
        }

        // Menu
        menu.add(new MenuItem("M01","Bia Tiger",30000,"Drink"));
        menu.add(new MenuItem("M02","Pepsi",15000,"Drink"));
        menu.add(new MenuItem("M03","Pizza",120000,"Food"));
        menu.add(new MenuItem("M04","Snack",50000,"Food"));

        for(MenuItem m : menu){
            modelMenu.addRow(new Object[]{m.getName(),m.getType(),m.getPrice()});
        }
    }

    private void login(){
        String id = txtId.getText();
        String pass = new String(txtPassword.getPassword());
        for(Customer c : customers){
            if(c.getId().equals(id) && c.getPassword().equals(pass)){
                currentCustomer = c;
                JOptionPane.showMessageDialog(this,"Login thành công!");

                // mở form chính (BidaFormChinh)
                new bida.Form.BidaFormChinh().setVisible(true);
                this.dispose();
                return;
            }
        }
        JOptionPane.showMessageDialog(this,"Login thất bại!");
    }

    private void signUp(){
        // giả lập tạo tài khoản mới
        String id = JOptionPane.showInputDialog(this,"Nhập ID:");
        String name = JOptionPane.showInputDialog(this,"Nhập tên:");
        String phone = JOptionPane.showInputDialog(this,"Nhập số điện thoại:");
        String email = JOptionPane.showInputDialog(this,"Nhập email:");
        String pass = JOptionPane.showInputDialog(this,"Nhập password:");

        if(id!=null && name!=null && pass!=null){
            customers.add(new Customer(id,name,phone,email,pass));
            JOptionPane.showMessageDialog(this,"Đăng ký thành công! Giờ bạn có thể login.");
        }
    }

    private void orderBida(){
        if(currentCustomer==null){
            JOptionPane.showMessageDialog(this,"Vui lòng login trước!");
            return;
        }
        int row = tableBida.getSelectedRow();
        if(row==-1){
            JOptionPane.showMessageDialog(this,"Chọn bàn trước!");
            return;
        }
        table t = tables.get(row);
        if(t.getStatus().equals("Trống")){
            t.setStatus("Đang chơi");
            modelBida.setValueAt("Đang chơi",row,1);
            currentCustomer.addOrder(new Order(t.getTableId(),1,50000,"Bida"));
            modelOrder.addRow(new Object[]{t.getTableId(),1,50000,"Bida"});
        } else {
            JOptionPane.showMessageDialog(this,"Bàn đang được sử dụng!");
        }
    }

    private void orderFood(){
        if(currentCustomer==null){
            JOptionPane.showMessageDialog(this,"Vui lòng login trước!");
            return;
        }
        int row = tableMenu.getSelectedRow();
        if(row==-1){
            JOptionPane.showMessageDialog(this,"Chọn món trước!");
            return;
        }
        MenuItem m = menu.get(row);
        String slStr = JOptionPane.showInputDialog(this,"Nhập số lượng:");
        try{
            int sl = Integer.parseInt(slStr);
            currentCustomer.addOrder(new Order(m.getName(),sl,m.getPrice()*sl,m.getType()));
            modelOrder.addRow(new Object[]{m.getName(),sl,m.getPrice()*sl,m.getType()});
        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Số lượng không hợp lệ!");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new CustomerGUI().setVisible(true));
    }
}
