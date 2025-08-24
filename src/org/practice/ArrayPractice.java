package org.practice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayPractice {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		
		li.add(105);
		li.add(205);
		li.add(305);
		li.add(405);
		li.add(505);
		li.add(605);
		li.add(405);
		li.add(805);
		li.add(405);
		//remove the value present in 2nd and 10thindex
		int b = li.remove(2);
		int c= li.remove(4);
		System.out.println("removed the 2nd index "+b+" "+c);
		//add value to 2nd index
		 li.add(2,50);
		 System.out.println("added 2nd index "+li);
		//replace the value 405 to 1000
		 int h =li.indexOf(405);
		 if(h!= -1) {
			 li.set(h, 1000);
		 }
		 System.out.println("the replaced index "+li);
	
		//get values using for loop
		for(int i =0; i<li.size(); i++) {
			int s = li.get(i);
			System.out.println("the for loop list "+s);
		}
		//get value using enhanced for loop
		for(int arr : li) {
			System.out.println("enhanced for loop "+arr);
		}
		
	
//		int a[] = new int[]{1,2,3,4,5,6,7,8,9,10};
//		//to find the value of index
//		int b = a[3];
//		System.out.println(b);
//		
//		int sum =0;
//		for (int arr1 : a) {
//			sum = sum + arr1;
//		}
//		System.out.println(sum);
//		
//		int a = arr.length;
//		System.out.println(a);
//		System.out.println(arr[4]);
//		arr[0] = 100;
//    	System.out.println(arr[0]);
//	
//	System.out.println("for loop");
//	for(int i=0;i<arr.length; i++) {
//		System.out.println(arr[i]);
//	}
//	System.out.println("Enhanced for loop");
//	for(int i : arr) {
//		System.out.println(i);
//	}
//	
//		for(int i=1;i<=10;i++) {
//			if(i==5) {
//				System.out.println(i);
//				continue;
//				
//			}
//			System.out.println(i);
//		}
 }

	}


