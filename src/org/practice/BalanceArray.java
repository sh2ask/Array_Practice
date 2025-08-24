package org.practice;

import java.util.ArrayList;
import java.util.List;

public class BalanceArray {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(90);
		li.add(10);
		li.add(10);
		li.add(40);
		li.add(50);
		System.out.println(li);
		List<Integer> list = new ArrayList<>();
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		list.add(70);
		//return common values
		li.retainAll(list);
	    System.out.println(li);
	    li.removeAll(list);
	    System.out.println(li);
	    
	}

}
