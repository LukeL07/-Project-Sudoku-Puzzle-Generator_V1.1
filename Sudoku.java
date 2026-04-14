import java.util.ArrayList;
import java.util.Random;

public class Sudoku {

    public static void main(String[] args) {
        int[][] Board = newBoard();
        printBoard(Board);
    }

    public static int[][] newBoard() {
        int[][] board = new int[9][9];

        ArrayList<Integer> base = new ArrayList();
        for (int i = 1; i <= 9; i++) {
            base.add(i);
        }
        
        Random rand = new Random();
        
        for (int i = base.size() - 1; i > 0; i--) {
            int random = rand.nextInt(i + 1); 
            int temp = base.get(i);
            base.set(i, base.get(random));
            base.set(random, temp);
        }
        
        int[] shifts = {0, 3, 6, 1, 4, 7, 2, 5, 8};
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int index = (col + shifts[row]) % 9;
                board[row][col] = base.get(index);
            }
        }

        return board;
    }

    public static void printBoard(int[][] board) {
        for (int row = 0; row < 9; row++) {
            if (row % 3 == 0 && row != 0) {
                System.out.println("+-------------------+");
            }

            for (int col = 0; col < 9; col++) {
                if (col % 3 == 0 && col != 0) {
                    System.out.print("| ");
                }

                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
}