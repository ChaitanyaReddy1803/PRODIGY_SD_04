import java.util.*;

public class SudokuSolver {
    private static final int SIZE = 9; // 9x9 Sudoku
    private static int solutionCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        System.out.println("Unsolved Sudoku:");
        printBoard(board);

        if (!isValidSudoku(board)) {
            System.out.println("Invalid Sudoku Puzzle! Please check your input.");
            return;
        }

        long startTime = System.currentTimeMillis();

        if (solveSudoku(board)) {
            long endTime = System.currentTimeMillis();
            System.out.println("\nSolved Sudoku:");
            printBoard(board);
            System.out.println("\nSolved in " + (endTime - startTime) + " ms");

            // Check if unique solution
            solutionCount = 0;
            countSolutions(copyBoard(board));
            if (solutionCount > 1) {
                System.out.println("⚠️ This Sudoku has multiple solutions.");
            } else {
                System.out.println("✅ Unique solution found.");
            }
        } else {
            System.out.println("No solution exists.");
        }
    }

    // Function to solve Sudoku using backtracking
    private static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= SIZE; num++) {
                        if (isSafe(board, row, col, num)) {
                            board[row][col] = num;

                            if (solveSudoku(board)) return true;

                            board[row][col] = 0; // backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true; // solved
    }

    // Function to count number of solutions
    private static void countSolutions(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= SIZE; num++) {
                        if (isSafe(board, row, col, num)) {
                            board[row][col] = num;
                            countSolutions(board);
                            board[row][col] = 0;
                        }
                    }
                    return;
                }
            }
        }
        solutionCount++;
    }

    // Validate initial Sudoku state
    private static boolean isValidSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int num = board[row][col];
                if (num != 0) {
                    board[row][col] = 0;
                    if (!isSafe(board, row, col, num)) return false;
                    board[row][col] = num;
                }
            }
        }
        return true;
    }

    // Check if placing num is safe
    private static boolean isSafe(int[][] board, int row, int col, int num) {
        for (int x = 0; x < SIZE; x++) {
            if (board[row][x] == num || board[x][col] == num) return false;
        }

        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num) return false;
            }
        }
        return true;
    }

    // Print Sudoku Board
    private static void printBoard(int[][] board) {
        for (int i = 0; i < SIZE; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < SIZE; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(board[i][j] == 0 ? ". " : board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Copy Sudoku board
    private static int[][] copyBoard(int[][] board) {
        int[][] newBoard = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            newBoard[i] = Arrays.copyOf(board[i], SIZE);
        }
        return newBoard;
    }
}
