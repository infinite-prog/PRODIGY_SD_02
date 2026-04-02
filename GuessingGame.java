package guessinggame;

import java.util.Scanner;
import java.util.Random;

public class GuessingGame {

	public static void main(String[] args) {
		
		System.out.println("WELCOME TO THE GUESSING GAME...GUESS A NUMBER BETWEEN 1 AND 100");
		System.out.println("YOU MAY START NOW!!!");
		
		Scanner in= new Scanner(System.in);
		Random random = new Random();
		
		int secret_num = random.nextInt(100)+1;
		int guess=0;
		int attempts=0;
		
		while(guess!=secret_num) {
			
			System.out.print("Enter your guess: ");
			guess = in.nextInt();
			attempts+=1;
			
			if(guess<secret_num) {
				
				System.out.println("Too Low!! Try Again");
				
			}
			
			else if (guess>secret_num) {
				
				System.out.println("Too High!! Try Again");
				
			}
			
			else {
				
				System.out.println("CONGRATULATIONS!!! You Aced It, The Number Is: " + guess);
				System.out.println("You Had " + attempts + " attempts");
				
			}
			
		}
		
		in.close();
		
	}

}
