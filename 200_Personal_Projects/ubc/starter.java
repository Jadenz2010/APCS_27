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
		public static Book longestBook(Book[] books){
			Book most=books[0];
			for(int i=books.length-1;i>=0;i--){
				if(books[i].getPages()>=most.getPages()){
					most=books[i];
				}
				
			}
			return most;
		}
		public static int totalPages(Book[] books, int minPages){
			int x=0;
			for(int i=0;i<books.length;i++){
				if(books[i].getPages()>=minPages){
					x+=books[i].getPages();
				}
			}
			return x;
		}


		
	}
}
