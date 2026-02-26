import java.util.Scanner;

public class game {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("  ___ ___ ___ ___ ___ ___ ___ __ ");
	char [][]board = new char [8][8];
	 for (int row = 0; row < board.length; row ++) {
	      for (int col = 0; col < board.length; col++) {
	        System.out.print(board[row][col] + "|__");
	        if (col ==7) {
	        	System.out.print("|");
	        }  
	      }
	      System.out.println();
	    }
}
}
