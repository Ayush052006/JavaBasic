package com.sudoku;

import java.util.Scanner;

public class Sudoku {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int[][] board = new int[6][6];
		System.out.println();
		initializeBoard(board);
		while (true) {
			if (boardfull(board)) {
				System.out.println("Game Win !!!");
				break;
			}
			System.out.println("ENTER NUMBER WRITE (1 to 6) :");
			int num = scanner.nextInt();
			if (num >= 1 && num <= 6) {
				System.out.println("ENTER THE ROW (1 TO 6)AND COL (1 TO 6) :");
				int row = scanner.nextInt() - 1;
				int col = scanner.nextInt() - 1;
				if (isValidMove(board, num, row, col) && board[row][col] == 0) {

					board[row][col] = num;
					printBoard(board);
				} else {
					
					continue;
				}
			} else {
				System.out.println("NUMBER SHOULD BE BETWEEN 1 AND 6 .");
				continue;
			}
		}
	}

	private static void initializeBoard(int[][] board) {
		System.out.println("  ___ ___ ___ ___ ___ __ ");
		for (int row = 0; row < board.length; row++) {
			for (int col = 0; col < board.length; col++) {
				System.out.print(board[row][col] + "|__");
				if (col == 5) {
					System.out.print("|");
				}
			}
			System.out.println();
		}
	}

	private static void printBoard(int[][] board) {
		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 6; j++) {
				System.out.print(board[i][j] + "| ");
			}
			System.out.println();
		}
	}

	private static boolean isValidMove(int[][] board, int userInput, int row, int col) {
		boolean isValidPosition = false;
		if (row >= 0 && row < 6 && col >= 0 && col < 6) {

			isValidPosition = true;
		}
		for (int i = 0; i <= 5; i++) {
			if (board[row][i] == userInput)
				isValidPosition = false;
		}
		for (int j = 0; j <= 5; j++) {
			if (board[j][col] == userInput)
				isValidPosition = false;
		}

		return isValidPosition;
	}

	private static boolean boardfull(int[][] board) {
		boolean isBoardFull = true;
		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 6; j++) {
				if (board[i][j] == 0) {
					isBoardFull = false;
				}
			}
		}
		return isBoardFull;
	}

}
