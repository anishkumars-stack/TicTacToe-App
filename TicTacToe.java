import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    private char[][] board;
    private char player1Symbol;
    private char player2Symbol;
    private int currentPlayer;

    public TicTacToe() {
        board = new char[3][3];
        initializeBoard();
        toss();
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    private void toss() {
        Random random = new Random();
        int result = random.nextInt(2);

        if (result == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = 2;
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        System.out.println("Player " + currentPlayer + " starts");
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }

    public void displayBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int getSlotInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter slot number (1-9): ");
        return scanner.nextInt();
    }

    public int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.displayBoard();

        int slot = game.getSlotInput();
        int[] position = game.convertSlotToIndex(slot);

        if (game.isValidMove(position[0], position[1])) {
            System.out.println("Valid move");
        } else {
            System.out.println("Invalid move");
        }
    }
}