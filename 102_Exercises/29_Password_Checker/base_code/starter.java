import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        System.out.println("There are "+char8(passwords)+" with a strength of 1.");
        System.out.println("There are "+sym(passwords)+" with a strength of 2.");
        System.out.println("There are "+both(passwords)+" with a strength of 3");
    }
 //There are 3 strengths to passwords.
// 1. If a password has 8 or more characters.
// 2. If a password has any of the following symbols: ! @ # $ % ^ & *
// 3. If 1 and 2 are both in used.

// Print out the number of valid passwords for each strength level. 

// Note: The String class has a contains() and length() method. contains(String) method takes in a character set and returns true 
// or false if it is in the String. length() method returns the length of how many characters are in the String value.        
	
         public static int char8(String[] passwords){            
            int n=0;
            for(int i=0;i<passwords.length;i++){
            if(passwords[i].length()>=8){
                n++;
                
            }
            }
                        return n;            
         }
         public static int sym(String[] passwords){
            int p=0;
            for(int i=0;i<passwords.length;i++){
            if(passwords[i].contains("!") ||
                passwords[i].contains("@") ||
                passwords[i].contains("#") ||
                passwords[i].contains("$") ||
                passwords[i].contains("%") ||
                passwords[i].contains("^") ||
                passwords[i].contains("&") ||
                passwords[i].contains("*")) {
                p++;
            }
            }
                return p;
         }
         public static int both(String[] passwords){
            int b=0;
            for(int i=0;i<passwords.length;i++){
                if(passwords[i].length()>=8&&
                     (passwords[i].contains("!") ||
                     passwords[i].contains("@") ||
                     passwords[i].contains("#") ||
                     passwords[i].contains("$") ||
                     passwords[i].contains("%") ||
                     passwords[i].contains("^") ||
                     passwords[i].contains("&") ||
                     passwords[i].contains("*"))) {
                       b++;
                    
                    }
                }
                return b;
            }

         } 


