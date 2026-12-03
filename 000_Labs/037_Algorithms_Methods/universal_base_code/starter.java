/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static int getArrayMax(int []arr){
		int max=0;
		for(int a=0;a<arr.length;a++){
			if(arr[a]>max){
				max=arr[a];
		}
		}
	return max;
	}
	public static int getArrayMin(int []arr){
		int min=arr[0];
		for(int a=0;a<arr.length;a++){
			if(arr[a]<min){
				min=arr[a];
			}
		}
			return min;
	}
	public static void toStringArray(int []arr){
		for(int i=0;i<100;i++){
			System.out.println(arr[i]);
		}
	
	}
	public static int getArrayAverage(int []arr){
		int a=0;
		for(int i=0;i<100;i++){
			int count=0;
			a=(arr[i]+a)/(count+1);
			count++;
		}
		return a;
	}

	public static void main(String args[]) {
		// Your code goes below here
		int [] arr= new int[100];
		for(int i=0;i<100;i++){
			arr[i]=(int)(Math.random()*100);
			

		}
		toStringArray(arr);
		 System.out.println("The average is "+getArrayAverage(arr));
		 System.out.println("The maximum is "+getArrayMax(arr));
		 System.out.println("The minimum is "+getArrayMin(arr));
		
	}
}
