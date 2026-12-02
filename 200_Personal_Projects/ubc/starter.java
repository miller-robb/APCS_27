/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();

		String[] color=new String[100];
		if(diff==1){
			int i=0;
			while(x==true){
				color[i]=getColorWord();
				Colors.print(color[i]);

			}
		}
		



		
	}
}
