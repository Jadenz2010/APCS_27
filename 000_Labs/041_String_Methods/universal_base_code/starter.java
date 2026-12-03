/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a first and last name with a space middle.");
		String name=sc.nextLine();
		boolean pop=false;
		for(int i=0;i<name.length()-1;i++){
			if((name.substring(i,i+1)).equals(" ")){
				pop=true;
				break;
			}
			else{
				pop=false;
			}
		}
		if(pop){
			System.out.println("The last name is: "+name.substring(name.indexOf(" ")));
		}
		else{
			System.out.println("You didn't enter a space!");
		}


		
	}
}
