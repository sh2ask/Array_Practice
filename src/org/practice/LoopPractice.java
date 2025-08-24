package org.practice;

public class LoopPractice {
	public static void main(String[] args) {
//		String s = "java is fun";
//		int i =1;
//		while(i<=5) {
//			System.out.println(s);
//			i++;
//		}
	
	int[][] arr = new int[2][3];
	
	arr[0][0] = 60;
	arr[0][1] = 10;
	arr[0][2] = 20;
	arr[1][0] = 30;
	arr[1][1] = 40;
	arr[1][2] = 50;
	
	System.out.println(arr[1][2]);
	//for(int i=0;i<2;i++)
	for(int[] arr1 : arr){
		//for(int j=0;j<3;j++) 
		for(int val : arr1){
			System.out.print(val+ " ");
		}
		System.out.println();
	}
	
	
	
	}
}
