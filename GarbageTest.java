package com.codegnan.oop;

public class GarbageTest {
	protected void finalize() {
		System.out.println("Garbage collector called finalized method ");
	}

	public static void main(String[] args) {
		GarbageTest obj=new GarbageTest();
		obj=null;
		
System.out.println("Requesting Garbage Collection .....");
System.gc();
System.out.println("Enf of Main");
	}

}
