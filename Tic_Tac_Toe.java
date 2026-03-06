package myfirstproject;
import java.util.Scanner;

public class Tic_Tac_Toe {
	static char[] board = {'1','2','3','4','5','6','7','8','9'};
	static char currentPlayer = 'X';
	
	
	static void printBoard() {
		System.out.println();
		System.out.println(board[0] + " | "+board[1] + " | " +board[2]);
		System.out.println("--+--+--");
		System.out.println(board[3] + " | "+board[4] + " | " +board[5]);
		System.out.println("--+--+--");
		System.out.println(board[6] + " | "+board[7] + " | " +board[8]);
		System.out.println();
	}
	static boolean validmove(int move){
		return move>= 1 && move <= 9 && board[move - 1]!='X' && board[move - 1] != 'O';
		
	}
	static boolean checkWinner() {
		int[][] winPositions = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
		for(int[] pos: winPositions) {
			if(board[pos[0]] == currentPlayer && board[pos[1]] == currentPlayer && board[pos[2]] == currentPlayer ) {
				return true;
			}
		}
		return false;
		
	}
	static boolean isDraw() {
		for(char ch : board) {
			if(ch!= 'X'&& ch!='O') {
				return false;
			}
		}
		return true;
	}
	static void switchplayer() {
		currentPlayer = (currentPlayer == 'X')? 'O':'X';
	}
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 int move;
		 while(true) {
			 printBoard();
			 System.out.print("Player"+ currentPlayer + ", Enter position between (1-9): ");
		      move  = sc.nextInt();
		      if(validmove(move)) {
		    	  board[move - 1] = currentPlayer;
		    	  if(checkWinner()) {
		    		  printBoard();
		    		  System.out.println("Player"+ currentPlayer+ " wins!..");
		    		  break;
		    	  }
		    	  if(isDraw()) {
		    		  printBoard();
		    		  System.out.println("Game is a draw! ");
		    		  break;
		    		  
		    		  
		    	  }
		    	  switchplayer();
		    	  
		      }
		      else{
		    	  System.out.println("Invalid move, try Again");
		    	  
		      }
		 
		 
		 
		 }
		 sc.close();
		 
		
		
	}

}
