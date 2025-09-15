package com.codegnan.oop;
import java.util.Date;
public class RuntimeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Runtime r=Runtime.getRuntime();
      System.out.println("Total memory of the heap : "+r.totalMemory());
      System.out.println("Free memory of the heap :"+r.freeMemory());
      for(int i=0;i<10;i++) {
    	  Date d=new Date();
    	  d=null;
      }
      System.out.println("Free memory of the heap :"+r.freeMemory());
      r.gc();
      //System.out.println();
      System.out.println("Free memory of the heap :"+r.freeMemory());
	}

}
