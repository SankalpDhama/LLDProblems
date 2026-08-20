package Strategy;

import Board.Board;
import enums.Player;

public class DiagonalStrategy implements IWinStrategy {
    public boolean checkWinner(Board board, int row, int col, Player p) {
        int n = board.getSize();
        int i = 0;
        int j = 0;
        boolean diag=true;
        while (i < n && j < n) {
            if (board.getCell(i,j) != p) {
                diag=false;
            }
            i++;
            j++;
        }
        i = 0;
        j = n - 1;
        boolean antiDiag=true;
        while (i < n && j >= 0) {
            if (board.getCell(i,j) != p) {
                antiDiag= false;
            }
            i++;
            j--;
        }
        return antiDiag||diag;
    }
}
