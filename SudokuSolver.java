public class SudokuSolver {
    private int[][] grid;
    public SudokuSolverHumanLogic(int[][] grid) {
        this.grid = grid;
    }
    public boolean solve() {
        while (applyLogicalDeductions()) {
        }
        return backtrackingSolver();
    }
    private boolean applyLogicalDeductions() {
        boolean progressMade = false;
        boolean changesMade;
        do {
            changesMade = false;
            changesMade |= nakedSingles();
            if (changesMade) {
                progressMade = true;
            }
        } while (changesMade);
        return progressMade;
    }
    private boolean nakedSingles() {
        boolean changesMade = false;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (grid[r][c] == 0) {
                    int singleCandidate = findNakedSingle(r, c);
                    if (singleCandidate != 0) {
                        grid[r][c] = singleCandidate;
                        changesMade = true;
                    }
                }
            }
        }
        return changesMade;
    }
    private int findNakedSingle(int row, int col) {
        boolean[] candidates = new boolean[10];
        for (int i = 1; i <= 9; i++) {
            candidates[i] = true;
        }
        for (int c = 0; c < 9; c++) {
            candidates[grid[row][c]] = false;
        }
        for (int r = 0; r < 9; r++) {
            candidates[grid[r][col]] = false;
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                candidates[grid[r + startRow][c + startCol]] = false;
            }
        }
        int count = 0;
        int singleCandidate = 0;
        for (int i = 1; i <= 9; i++) {
            if (candidates[i]) {
                count++;
                singleCandidate = i;
            }
        }
        return count == 1 ? singleCandidate : 0;
    }
    private boolean backtrackingSolver() {
        int[] emptyCell = findEmptyLocation();
        if (emptyCell == null) {
            return true;
        }
        int row = emptyCell[0];
        int col = emptyCell[1];
        for (int num = 1; num <= 9; num++) {
            if (isSafe(row, col, num)) {
                grid[row][col] = num;
                if (backtrackingSolver()) {
                    return true;
                }
                grid[row][col] = 0;
            }
        }
        return false;
    }
    private int[] findEmptyLocation() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid[row][col] == 0) {
                    return new int[]{row, col};
                }
            }
        }
        return null;
    }
    private boolean isSafe(int row, int col, int num) {
        for (int x = 0; x < 9; x++) {
            if (grid[row][x] == num || grid[x][col] == num) {
                return false;
            }
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i + startRow][j + startCol] == num) {
                    return false;
                }
            }
        }
        return true;
    }
    public void printGrid() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("---------------------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] sudokuGrid = {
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
        SudokuSolverHumanLogic solver = new SudokuSolverHumanLogic(sudokuGrid);
        System.out.println("Unsolved Sudoku Grid:");
        solver.printGrid();
        if (solver.solve()) {
            System.out.println("\nSolved Sudoku Grid:");
            solver.printGrid();
        } else {
            System.out.println("\nNo solution exists for the given Sudoku puzzle.");
        }
    }
}