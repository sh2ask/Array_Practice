package org.practice;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class AnotherArrayPractice {
	public static void main(String[] args) {
		
    		List<Integer> l = new ArrayList<Integer>();
   			
   			l.add(100);
   			l.add(200);
   			l.add(300);
   			l.add(400);
   			l.add(500);
   			l.add(100);
   			l.add(300);
   			l.add(100);
   			l.add(100);
   			
   			System.out.println(l);
   			
   			Set<Integer> dup = new HashSet<Integer>(l);
   			System.out.println(dup);
   			
   			int duplicate = l.size() - dup.size();
   					System.out.println(duplicate);
   			
	}
}
   			
		

	