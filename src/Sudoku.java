import java.util.Scanner;

public class Sudoku {
	static Scanner scanner = new Scanner(System.in);
	static int board[][] = new int[9][9];

	public static void main(String[] args) {
		startGame();
	}

	private static void startGame() { 
		initGame();
		while (true) {

			if (winCondition(board)) {
				System.out.println("You Won!!!!!!!!");
				break;
			}

			System.out.println("Enter the number(1-9)");
			int a = scanner.nextInt();
			if (a < 1 || a > 9) {
				System.err.println("Invalid value!!!");
				continue;
			}
			System.out.println("enter row (1-9)");
			int row = scanner.nextInt();
			if (row < 1 || row > 9) {
				System.err.println("Invalid value for row!!!");
				continue;
			}
			System.out.println("Enter col (1-9) ");
			int col = scanner.nextInt();
			if (col < 1 || col > 9) {
				System.err.println("Invalid value for column!!!");
				continue;
			}
			if (validMove(board, row, col, a)) {
				board[--row][--col] = a;
				displayBoard(board);
			} else {
				System.err.println("Invalid Move!!!!");
				continue;
			}
		}
	}

	private static boolean validMove(int[][] board, int row, int col, int input) {
		boolean isValidMove = Boolean.FALSE;
		if (board[row - 1][col - 1] == 0 && checkDuplicateInRow(board, row, col, input)
				&& checkDuplicateInCol(board, row, col, input)) {
			isValidMove = Boolean.TRUE;
		}
		return isValidMove;
	}

	private static boolean checkDuplicateInCol(int[][] board, int row, int col, int a) {
		boolean isValidPostion = true;
		int columnToCheck = col - 1;
		for (int i = 0; i < board.length; i++) {
			if (board[i][columnToCheck] == a) {
				isValidPostion = false;
				break;
			}
		}
		return isValidPostion;
	}

	private static boolean checkDuplicateInRow(int[][] board, int row, int col, int a) {
		boolean isValidPostion = true;
		int rowToCheck = row - 1;
		for (int i = 0; i < board.length; i++) {
			if (board[rowToCheck][i] == a) {
				isValidPostion = false;
				break;
			}
		}
		return isValidPostion;
	}

	private static void initGame() {
		displayBoard(board);
	}

	private static void displayBoard(int[][] board2) {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				System.out.print(board[i][j] + "| ");
			}
			System.out.println();
		}
	}

	private static boolean winCondition(int[][] board) {
		boolean isBoardFull = true;
		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (board[i][j] == 0) {
					isBoardFull = false;
				}
			}
		}
		return isBoardFull;
	}
}
