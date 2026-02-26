 import java.util.Scanner;

public class tikTakToeGame {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		char[][] board = new char[3][3];
		while (true) {
			System.out.println("ENTER 1 TO PLAY NEW GAME \n 2 TO CONTINUE GAME \n 0 TO EXIT :");
			int choice = scanner.nextInt();
			String player1 = null;
			String player2 = null;
			if (choice == 0) {
				System.out.println("EXIT !!!");
				break;
			}
			if (choice == 1) {

				System.out.println("# NEW GAME #");
				System.out.println("ENTER PLAYER1 NAME : 'X' OR 'O' :");
				scanner.nextLine();
				String name = scanner.nextLine();
				if (name.equalsIgnoreCase("X")) {
					System.out.println("PLAYER 1 NAME IS " + name);
					System.out.println("PLAYER 2 NAME IS O");
					player1 = name;
					player2 = "O";
				} else if (name.equalsIgnoreCase("O")) {
					System.out.println("PLAYER 1 NAME IS " + name);
					System.out.println("PLAYER 2 NAME IS 'X' .");
					player1 = name;
					player2 = "X";
				} else {
					System.out.println("WRONG NAME ENTER! PLEASE RENAME IT ");
					break;
				}
				initializeBoard(board);
				while (true) {
					if (boardfull(board)) {
						System.out.println("GAME OVER !!!");
						break;
					}
					System.out.println("PLAYER " + player1 + " ENTER ROW AND COL :");

					int row = scanner.nextInt() - 1;
					int col = scanner.nextInt() - 1;

					if (isValidMove(row, col) && board[row][col] == '\u0000') {
						board[row][col] = player1.charAt(0);
					} else {
						continue;
					}
					if (winGame(board, player1.charAt(0))) {
						System.out.println(player1.charAt(0) + " : WINS");
						break;
					}
					printboard(board);
					while (Boolean.TRUE) {
						if (boardfull(board)) {
							System.out.println("GAME OVER !!!");
						}
						System.out.println("PLAYER " + player2 + " ENTER ROW AND COL :");
						int row1 = scanner.nextInt() - 1;
						int col1 = scanner.nextInt() - 1;
						if (isValidMove(row1, col1) && board[row1][col1] == '\u0000') {
							board[row1][col1] = player2.charAt(0);
							printboard(board);
							if (winGame(board, player2.charAt(0))) {
								System.out.println(player2.charAt(0) + " : WINS");
								break;
							}
							break;
						} else {
							continue;
						}

					}

				}

			}
		}
	}

	private static void printboard(char[][] board) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + "| ");
			}
			System.out.println();
		}
	}

	private static boolean isValidMove(int row, int col) {
		boolean isValidPosition = false;
		if (row >= 0 && row < 3 && col >= 0 && col < 3) {
			isValidPosition = true;
		}
		return isValidPosition;
	}

	private static boolean winGame(char[][] board, char player) {
		boolean isWin = false;
		if (board[0][0] == player && board[0][1] == player && board[0][2] == player
				|| board[1][0] == player && board[1][1] == player && board[1][2] == player
				|| board[2][0] == player && board[2][1] == player && board[2][2] == player) {
			isWin = true;
		} else if (board[0][0] == player && board[1][0] == player && board[2][0] == player
				|| board[0][1] == player && board[1][1] == player && board[2][1] == player
				|| board[0][2] == player && board[1][2] == player && board[2][2] == player) {
			isWin = true;
		} else if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			isWin = true;
		} else if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			isWin = true;
		} else {
			isWin = Boolean.FALSE;
		}
		return isWin;
	}

	private static void initializeBoard(char[][] board) {
		for (int row = 0; row < board.length; row++) {
			for (int col = 0; col < board.length; col++) {
				System.out.print(board[row][col] + "__");
			}
			System.out.println();
		}
	}

	private static boolean boardfull(char[][] board) {
		boolean isBoardFull = true;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == '\u0000') {
					isBoardFull = false;
				}
			}
		}
		return isBoardFull;
	}
}
