package com.codegnan.oop;

//Coffee.java
class Coffeeshop {
 String type;
 String size;
 String sugar;

 // Constructor to initialize fields
 Coffeeshop(String type, String size, String sugar) {
     this.type = type;
     this.size = size;
     this.sugar = sugar;
 }

 // Method to display order details
 void displayOrder() {
     System.out.println("Coffee Type : " + type);
     System.out.println("Size        : " + size);
     System.out.println("Sugar       : " + sugar);
     System.out.println("---------------------------");
 }
}

//CoffeeShop.java
public class Coffee {
 public static void main(String[] args) {
     // Creating at least 3 coffee orders using constructors
	 Coffeeshop order1 = new Coffeeshop("Latte", "Small", "Yes");
	 Coffeeshop order2 = new Coffeeshop("Espresso", "Medium", "No");
	 Coffeeshop order3 = new Coffeeshop("Cappuccino", "Large", "Yes");

     // Displaying all orders
     System.out.println("Customer Coffee Orders:");
     System.out.println("---------------------------");
     order1.displayOrder();
     order2.displayOrder();
     order3.displayOrder();
 }
}