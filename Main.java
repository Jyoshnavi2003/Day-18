package com.codegnan.oop;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Box myBox1=new Box();
        myBox1.height=1.0;
        myBox1.width=2.0;
        myBox1.depth=2.0;
        double vol;
        vol=myBox1.height*myBox1.width*myBox1.depth;
        System.out.print(" Volume of Box1 is : "+vol);
        System.out.println();
        Box myBox2=new Box();
        myBox2.height=3.0;
        myBox2.width=2.0;
        myBox2.depth=4.0;
        vol=myBox2.height*myBox2.width*myBox2.depth;
        System.out.print(" Volume of Box2 is : "+vol);
	}
}
