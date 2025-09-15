package com.codegnan.oop;

public class Person {
	String name;
	int age;
     public Person(String name,int age) {
    	 this.name=name;
    	 this.age=age;
     }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Person p1=new Person("Jyoshna",22);
         System.out.println(p1.name+"----"+p1.age);
         Person p2=new Person("Ammulu",22);
         System.out.println(p2.name+"----"+p2.age);
         Person p3=new Person("triveni",22);
         System.out.println(p3.name+"----"+p3.age);
	}

}
