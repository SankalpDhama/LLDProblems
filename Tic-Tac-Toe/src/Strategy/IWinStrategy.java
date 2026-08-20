package Strategy;

import Board.Board;
import enums.Player;

public interface IWinStrategy {
    boolean checkWinner(Board board, int row, int col, Player p);
}
