package Strategy;

import Board.Board;
import enums.Player;

public class VStrategy implements IWinStrategy{
    @Override
    public boolean checkWinner(Board board, int row, int col, Player p) {
        int n = board.getSize();
        for(int i=0;i<n;i++){
            if(board.getCell(i,col)!=p){
                return false;
            }
        }
        return true;
    }
}
