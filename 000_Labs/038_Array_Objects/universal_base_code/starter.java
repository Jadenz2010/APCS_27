/*
 *	Author:  Jadden Zheng
 *  Date: 11/19/26
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Wizard []Wizard=new Wizard[100];
		Warrior []Warrior=new Warrior[100];
		for(int i=0; i<100;i++){
			Wizard[i]=new Wizard();
			Warrior[i]=new Warrior();

		}
		
		int x=Warrior.length;
		int y=Wizard.length;
		boolean turn=true;
		
		while(x>0&&y>0){
			Warrior A=Warrior[x-1];
			Wizard B=Wizard[y-1];
			if(turn==true){
			A.attack(B);	
			if(A.isDead()){
				x--;
			}
			}
			if(turn==false){
				B.attack(A);
			if(B.isDead()){
				y--;	
			}
			
			}
			turn=!turn;
		}
		
		if(x==0&&y>0){
		System.out.println("Wizards won with "+y+" left in their army");
		}
		else if(y==0&&x>0){
			System.out.println("Warriors won with "+x+" left in their army");
		}
		else{
			System.out.println("It was a tie.");
		}
	}
}

