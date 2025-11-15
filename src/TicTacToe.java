import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args)
    {
        boolean playAgain;
        do {
            clearBoard();
            String player = "X";
            boolean gameOver = false;
            int moves = 0;

            while (!gameOver)
            {
                displayBoard();
                System.out.println("Player " + player + "s turn.");

                int row, col;
                boolean validMove = false;

                do {
                    row = SafeInput.getRangedInt(in, "Enter row", 1, ROWS) - 1;
                    col = SafeInput.getRangedInt(in, "Enter column", 1, COLS) - 1;

                    if (board[row][col].equals(" ")) {
                        validMove = true;
                    }
                    else
                    {
                        System.out.println("The spot is already taken, Please choose another!");
                    }
                } while (!validMove);

                board[row][col] = player;
                moves++;

                if (isWin(player))
                {
                    displayBoard();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                }
                else if (moves == ROWS * COLS)
                {
                    displayBoard();
                    System.out.println("There is a tie!");
                    gameOver = true;
                } else
                {
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
        } while (playAgain);

        System.out.println("Thanks for playing Tic Tac Toe!");
    }

    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void displayBoard() {
        System.out.println();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c]);
                if (c < COLS - 1) System.out.print(" |");
            }
            System.out.println();
            if (r < ROWS - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagWin(String player) {
        return (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) ||
                (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player));
    }
}