import java.util.Scanner;

public class suduko {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int board[][] = new int[10][10];
		while (true) {
			for (int i = 1; i < board.length; i++) {
				for (int j = 1; j < board.length; j++) {
					System.out.print(board[i][j] + "| ");
				}
				System.out.println();
			}
			System.out.println("Enter the number(1-9)");
			int a = scanner.nextInt();
			System.out.println("enter row (1-9) and col (1-9) ");
			int x = scanner.nextInt();
			int y = scanner.nextInt();
			board[x][y] = a;
		}
	}

	private static void isvalidmove(int[][] board, int x, int y, int a) {
		boolean isValidPosition = false;
		for (a = 1; a <= 9; a++) {
			for (x = 1; x <= 9; x++) {
				for (y = 1; y <= 9; y++) {
					isValidPosition = true;
				}
			}

		}
		boolean isValidPosition1 = true;

	}

	private static boolean boardfull(int[][] board) {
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
