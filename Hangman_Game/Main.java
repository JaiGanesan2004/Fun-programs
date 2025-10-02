package Hangman;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InputStream fileStream = Main.class.getResourceAsStream("words.txt");
		ArrayList<String> words = new ArrayList<>();
		
		if (fileStream == null) {
		    System.out.println("File not found!");
		    return;
		}
		
		try(BufferedReader reader = new BufferedReader(new InputStreamReader(fileStream))){
			String line;
			while((line = reader.readLine()) != null) {
				words.add(line.trim());
				
			}
		}
		
		catch(FileNotFoundException e) {
			System.out.println("Cannot find file");
			
		}
		
		catch(IOException e) {
			System.out.println("Something went wrong");
		}
		
		Random rand = new Random();
		
		String word = words.get(rand.nextInt(words.size()));
		
		
		Scanner scn=new Scanner(System.in);
		ArrayList<Character> wordSep= new ArrayList<>(); 
		int wrongGuesses = 0;
		for(int i = 0; i < word.length(); i++) 
			wordSep.add('_');
		
		System.out.println("###########################");
		System.out.println("Welcome to the Hangman Game");
		System.out.println("###########################");

		int wongGuesses = 0;
		while(wongGuesses <8) {
			System.out.println(getHangmanArt(wongGuesses));
			
			System.out.println("Word: ");
			for(char c : wordSep)
				System.out.print(c+" ");
			
			System.out.print("\nGuess the letter: ");
			char guess = scn.next().toLowerCase().charAt(0);
			
			
			if(word.indexOf(guess) >=0) {
				//System.out.println("Correct guess"+Character.toChars(1F600));
				System.out.print("Correct guess! \n");
				for(int i= 0; i <word.length(); i++) {
					if(word.charAt(i) == guess) {
						wordSep.set(i, guess);
					}
				}
				
				if(!wordSep.contains('_')) {
					System.out.println(getHangmanArt(wongGuesses));
					System.out.println("***********");
					System.out.println("YOU WIN!!!!");
					System.out.println("***********");
					break;
				}
			}
			
			else {
				System.out.print("Wrong guess! \n");
				wongGuesses++;
			}
		}
		
		if(wongGuesses >=8) {
			System.out.println(getHangmanArt(wongGuesses));
			System.out.println("****************");
			System.out.println("GAME OVER LOL!!!");
			System.out.println("****************");
			System.out.println("The word is: "+ word);
			
		}
		
		scn.close();
	
	}
	
	public static String getHangmanArt(int wrongGuess) {
		
		return switch(wrongGuess) {
		case 0 -> """
				
				
				
				
				
				

				""";
		case 1 -> """
		 ______
		|      |
		|      |
		|      |
		|      |
		|______|
				""";
				
		case 2 -> """
		 ______		
		|   |  |
		|      |
		|      |
		|      |
		|______|
				""";
				
		case 3 -> """
		 ______		
		|   |  |
		|   O  |
		|      |
		|      |
		|______|
				""";
				
		case 4 -> """
		 ______		
		|   |  |
		|   O  |
		|   |  |
		|      |
		|______|
				""";
				
		case 5 -> """
		 ______		
		|   |  |
		|   O  |
		|  /|  |
		|      |
		|______|
				""";
				
		case 6 -> """
		 ______		
		|   |  |
		|   O  |
		|  /|\\ |
		|      |
		|______|
				""";
				
		case 7 -> """
		 ______		
		|   |  |
		|   O  |
		|  /|\\ |
		|  /   |
		|______|
				""";
				
		case 8 -> """
		 ______		
		|   |  |
		|   O  |
		|  /|\\ |
		|  / \\ |
		|______|
				""";
				
		default ->
		"";
		};
		
	}
}
