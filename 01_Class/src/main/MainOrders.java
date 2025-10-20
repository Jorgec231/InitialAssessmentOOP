/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import model.Order;

/**
 *
 * @author Jorge
 */
public class MainOrders {
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        Order o1 = new Order("0001", "Mechanical keyboard", 3, 49.99);
        Order o2 = new Order("0002", "Laptop", 2, 549.99);
        Order o3 = new Order("0003", "Monitor", 2, 120);
        
        o1.showSummary(); 
        o2.showSummary();
        o3.showSummary();
        
        double preciofinal= o1.calculateAmount()+o2.calculateAmount()+o3.calculateAmount();
        System.out.println("Precio final: "+preciofinal); 
        
        
      
    }
}
