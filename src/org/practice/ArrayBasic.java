package org.practice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class ArrayBasic {
	public static void main(String[] args) {
		//sum and average of array
		int[] a = {1,2,3,4,5,6,7,8,9,10};
		int sum =0;
		int count =0;
		double avg=0;
//		for(int a1 : a) {
//			count++;
//			sum = sum+a1;
//			}
//		System.out.println(sum);
//		//average = sum of value/number of values
//	
//		avg = sum/count;
//		System.out.println("sum and avg is "+sum +"," +avg);
	//average should be 7.0
		for(int i=3;i<a.length; i++) {
			count++;
			sum = sum+a[i];
			}
		avg = sum/count;
		System.out.println("sum"+sum+"avg +"+avg);
	
//	remove duplicates from array
	int[] b = {10,20,10,30,40,50,50};
	Set<Integer> s1 = new HashSet<Integer>();
	for(int num : b) {
		s1.add(num);
	}
	System.out.println(s1);
	//create new arraylist and find length
	List<Integer> li = new ArrayList<>();
	li.add(10);
	li.add(10);
	li.add(20);
	li.add(30);
	li.add(90);
	li.add(10);
	li.add(30);
	li.add(40);
	li.add(50);
	li.add(10);
	//get the value of 2nd index
	int h = li.get(2);
	System.out.println("the second index is"+h);
	//t0 find the index of all the duplicates
	int c = li.size();
	int y = li.indexOf(10);
	for(int i=0; i<li.size(); i++) {
		if(li.get(i) == 10) {
			System.out.println("found i "+i);
		}  
		}
	System.out.println(c);
	//create new LinkedLIst and find length
	List<Integer> list = new LinkedList<>();
	list.add(100);
	list.add(200);
	list.add(300);
	list.add(300);
	list.add(500);
	list.add(500);
	list.add(700);
	//convert the list to set that is no duplicates allowed in set
	Set<Integer> s = new HashSet<Integer>(list);
		System.out.println("convert to set "+s);
	
	//find the index of the value
	int d = list.size();
	System.out.println(d);
	int z = list.indexOf(700);
	System.out.println(z);
	
	
	
	}
}
	
	
	
	
	
	

