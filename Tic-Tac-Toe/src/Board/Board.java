package Board;

import enums.Player;

public class Board {
    private final int size;
    private final Player[][] board;

    public Board(int n) {
        this.size = n;
        board = new Player[n][n];
    }

    public boolean addPiece(int row, int col, Player p) {
        if (row >= size || col >= size) {
            return false;
        }
        if (!isEmpty(row, col)) {
            return false;
        }
        board[row][col] = p;
        return true;
    }

    private boolean isEmpty(int row, int col) {
        return board[row][col] == null;
    }

    public boolean isFree() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public Player getCell(int row, int col) {
        return board[row][col];
    }

    public int getSize() {
        return this.size;
    }
}

