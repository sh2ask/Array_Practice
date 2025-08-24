package org.practice;

public class DataTypesVariables {
	public static void main(String[] args) {
		
		
	
	
		
	int num1 = 5, num2 = 10;
	int sum = num1 + num2;
	int product = num1*num2;
	int diff = num1 - num2;
	int Quo = num1 % num2;
	System.out.println("Sum = " + sum + ",Product = " + product + ",Diff = " + diff +",Quo =" + Quo );
	
	
	String firstName = "Alex";
	String lastName = "Simth";
	int dob = 2005;
	System.out.println("Name:" + firstName + lastName +", DOB:" + dob );
	
	int score = 50;
	int nscore = score + 20;
	System.out.println("New score is:" + nscore);
	nscore = nscore - 10;
	System.out.println("Score is:" + nscore);
	
	double radius = 7.5;
	double pi = 3.14159;
	double area = pi*radius*radius;
	System.out.println("Area of circle:" + area);
	
	int x = 10;
	double d = x;
	System.out.println(d);
	double y = 9.7;
	int z = (int) y;
	System.out.println(z);
	
	int a = 5;
	int b= 10;
	int c = a;
	 a = b;
	 b = c;
	 System.out.println(a +","+ b);
	 
	 char letter = 'A';
	 int code = (int) letter;
	 System.out.println(code);
	 
	
	
	
	
	
	
	
	}

}
