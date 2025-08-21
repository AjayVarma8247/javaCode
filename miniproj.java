package aja;

import java.util.Random;
import java.util.Scanner;

public class miniproj {

	public static void main(String[] args) {
     //mini project 1
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		int secreateno=r.nextInt(100)+1;   //+1 is used to get no b/w 1 to 100,if +1 isnothere the no will come b/w 0 to99
		int guess;
		int attempts=0;
	System.out.println("Welcome to the no geussing name");
	System.out.println("I have picked no between 1 to 100");
	System.out.println("Can u guess?");
	do {
		System.out.println("Guess a no:");
		 guess=sc.nextInt();
		attempts++;
		
		if(guess>secreateno)
			System.out.println("The no is too high,Try again");
		else if(guess<secreateno)
		System.out.println("The no is too low,Try again");
		else
			System.out.println("correct! u guessed it "+attempts+" attempts");
	}
	while(guess !=secreateno);  //this statement is used to "Repeat the loop as long as the user's guess is not equal to the secret number."


	sc.close();
	
	}

}
