package bida.model;

import java.util.ArrayList;

public class Customer {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String password;
    private ArrayList<Order> orderHistory;

    public Customer(String id, String name, String phone, String email, String password){
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.orderHistory = new ArrayList<>();
    }

    public String getId(){ return id; }
    public String getName(){ return name; }
    public String getPhone(){ return phone; }
    public String getEmail(){ return email; }
    public String getPassword(){ return password; }
    public ArrayList<Order> getOrderHistory(){ return orderHistory; }

    public void addOrder(Order o){
        orderHistory.add(o);
    }
}
