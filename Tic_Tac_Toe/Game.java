package Trial;
import java.util.Scanner;

public class Game {

	public static void main(String[] args) {
		//Board Creation section
			char[][] board = new char[3][3];
			for(int row=0;row<board.length;row++) {
				for(int col = 0;col<board[row].length;col++) {
					board[row][col] = ' ';
				}
			}
			
			//setting the character for player
			char player = 'X';
			boolean gameOver=false;
			
			Scanner scn = new Scanner(System.in);
			
			//keep playing game till gameOver value=true
			while(!gameOver) {
				
				//printing board
				printBoard(board);
				System.out.print("Player "+ player+" enter: ");
				
				//get row & column input
				int row=scn.nextInt();
				int col=scn.nextInt();
				
				//replace blank for player character
				if(board[row][col]==' ') {
					if(row < 0 || row > 2 || col < 0 || col > 2) {
						System.out.println("Invalid Input,Try again");
						continue;
					}
					
					board[row][col]=player;
					
					//to check if any matching pattern is there
					gameOver = haveWon(board,player);
					
					//declaring winner
					if(gameOver) {
						System.out.println("Player "+player +" has won");
					}
					
					else if(boardFull(board)) {
						System.out.println("Tie game");
						gameOver=true;
					}
					else {
						player=(player=='X')? 'O':'X';
					}
				}
				
				
				else {
					System.out.println("Invalid move");
				}
				
				
				
			}
			printBoard(board);
	}

	public static boolean boardFull(char[][] board) {
		for (int row = 0; row < board.length; row++) {
	        for (int col = 0; col < board[row].length; col++) {
	            if (board[row][col] == ' ') {
	                return false;
	            }
	        }
	    }
	    return true;
	}

	public static boolean haveWon(char[][] board, char player) {
		//for Horizontal matching
		for(int row=0;row<board.length;row++) {
			if(board[row][0] == player && board[row][1]==player && board[row][2]==player) {
				return true;
			}
		}
		
		//for Vertial matching
		for(int col=0;col<board.length;col++) {
			if(board[0][col] == player && board[1][col]==player && board[2][col]==player) {
				return true;
			}
		}
		
		//for left-right diagonal matching
		if(board[0][0]==player && board[1][1]==player && board[2][2]==player) {
			return true;
		}
		
		//for right-left diagonal matching
		if(board[0][2]==player && board[1][1]==player && board[2][0]==player) {
			return true;
		}
		
		
		return false;
	}

	public static void printBoard(char[][] board) {
		//board pattern
		for (int row = 0; row < board.length; row++) {
	        for (int col = 0; col < board[row].length; col++) {
	            System.out.print(" " + board[row][col] + " ");
	            
	            //2 '|' between elements
	            if (col < board[row].length - 1) 
	            	System.out.print("|");
	        }
	        System.out.println();
	        
	        //design pattern 
	        if (row < board.length - 1) {
	            System.out.println("---+---+---");
	        }
	    }
	}

}
