package org.practice;

import java.util.ArrayList;
import java.util.List;

public class Day4Practise {
	public static void main(String[] args) {

    List<String> item = new ArrayList<String>();
    
    item.add("apple");
    item.add("banana");
    item.add("grape");
    item.add("apple");
    item.add("banana");
    item.add("apple");
    item.add("banana");
    //get the value of 2nd index
    String s = item.get(2);
    System.out.println(s);
     System.out.println(item);
    List<String> dup = new ArrayList<String>();
    int dupCount = 0;
    
    for(String l:item) {
    	if(!dup.contains(l)) {
    		dup.add(l);
    		}else {
    			dupCount ++;
    			
    		}
    	}
    
    System.out.println(dup);
    System.out.println(dupCount);
	}
}

