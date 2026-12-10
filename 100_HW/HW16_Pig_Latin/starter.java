/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
		System.out.println("Please enter a sentence:");
      Scanner sc=new Scanner(System.in);
      String pig=sc.nextLine();
      int countWords=0;
      for(int i=0;i<pig.length();i++){
         if(pig[i].contains=" "){
            countWords++;
         }
      }
      System.out.println("Here's your sentence in Pig Latin!");
      for(int i=0; i<countWords;i++){
         String []arr=new String[countWords];
         arr[i]=pig.substring(i,pig.indexOf(" ")); 
      }
	}
   
}
