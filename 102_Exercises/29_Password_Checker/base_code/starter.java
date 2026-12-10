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
        int weak=0;
        int medium=0;
        int strong=0;
        int a=0;
        for(int x=0; x<passwords.length;x++){
            a=0;
            if(passwords[x].length()>=8){
                a=a+1;
            }
            if(passwords[x].contains("!")||passwords[x].contains("@")||passwords[x].contains("#")||passwords[x].contains("$")||passwords[x].contains("%")||passwords[x].contains("^")||passwords[x].contains("&")){
                a=a+1;
            }
            if(a==2){
                a=3;
            }
            if(a==0){
                weak=weak+1;

            }
            if(a==1){
                medium=medium+1;
            }
            if(a==3){
                strong=strong+1;
            }
        }
        System.out.println("# of Weak: "+weak);
        System.out.println("# of Medium: "+medium);
        System.out.println("# of Strong: "+strong);


		
	}
}
