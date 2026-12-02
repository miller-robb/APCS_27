/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] wiz=new Wizard[100];
		Warrior[] war=new Warrior[100];

		for(int x=0;x<wiz.length;x++){
			wiz[x]=new Wizard("Dumbledore");
			war[x]=new Warrior("Malfoy");
		}

		int wizNum=99;
		int warNum=99;

		while(wizNum>0 && warNum>0){
			wiz[wizNum].attack(war[warNum]);
			if(war[warNum].isDead()){
				warNum=warNum-1;
			}
			war[warNum].attack(wiz[wizNum]);
			if(wiz[wizNum].isDead()){
				wizNum=wizNum-1;
			}

		}
		if(wizNum==0){
			System.out.println("Warriors win with "+warNum+" fighters left!");
		}
		if(warNum==0){
			System.out.println("Wizards win with "+wizNum+" fighters left!");
		}

	}
}
