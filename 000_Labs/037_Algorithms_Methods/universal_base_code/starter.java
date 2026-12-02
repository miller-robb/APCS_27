/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void arrayToString(int[] x){
		for(int i=0; i<x.length; i++){
			if(i!=x.length-1){
			System.out.print(x[i]+", ");
			}
			else{
				System.out.println(x[i]);
			}
		}
	}
	public static int getArrayAverage(int[] x){
		int total=0;
		for(int i=0; i<x.length; i++){
			total=x[i]+total;
		}
		return total/(x.length);
	}
	public static int getArrayMin(int[] x){
		int min=x.length-1;
		for(int y=0; y<x.length; y++){
			if(x[y]<min){
				min=x[y];
			
			}
		}
		return min;
	}
	public static int getArrayMax(int[] x){
		int max=0;
		for(int z=0; z<x.length; z++){
			if(x[z]>max){
				max=x[z];
			
			}
		}
		return max;
	}
	public static void main(String args[]) {
		int[] arr=new int[100];
		for(int x=0; x<arr.length; x++){
			arr[x]=(int)(Math.random()*99)+1;
		}


		System.out.println("Array values: ");
		arrayToString(arr);
		System.out.println();

		System.out.print("Average: ");
		int num=getArrayAverage(arr);
		System.out.println(num);
		System.out.println();

		System.out.print("Maximum value: ");
		int maxi=getArrayMax(arr);
		System.out.println(maxi);
		System.out.println();

		System.out.print("Minimum value: ");
		int mini=getArrayMin(arr);
		System.out.println(mini);
		


		



		
	}
}
