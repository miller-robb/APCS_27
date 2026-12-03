/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter a word or sentence: ");
		String sen=sc.nextLine();
		System.out.println("--------------------------------------------------");
		for(int x=0;x<sen.length();x++){
			System.out.println(sen.substring(x,x+1));


		}
			


		
	}
}
