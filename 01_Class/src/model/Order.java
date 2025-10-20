/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Jorge
 */
public class Order {
    String code;
    String product;
    int quantity;
    double unitPrice;

    public Order(String code, String product, int quantity, double unitPrice) {
        this.code = code;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
    
    public double calculateAmount(){
       
        return this.quantity*this.unitPrice;
    }
    
    public void showSummary(){
        System.out.println("\nOrder: " +this.code);
        System.out.println("Product: " +this.product);
        System.out.println("Quantity: " +this.quantity);
        System.out.println("Unit price: " +this.unitPrice);
        System.out.println(calculateAmount());
        
    }
    
    
    
}
