import Board.Board;
import Strategy.IWinStrategy;
import enums.GameStatus;
import enums.Player;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class Game {
    private final Deque<Player> turn;
    private final Board board;
    private final List<IWinStrategy> strategy;
    private final Random rand;

    Game(int n, List<IWinStrategy> strategy) {
        this.board = new Board(n);
        this.strategy = strategy;
        rand = new Random();
        turn = new ArrayDeque<>();
        turn.offerLast(Player.O);
        turn.offerLast(Player.X);

    }

    public GameStatus startGame() {
        GameStatus gameStatus = GameStatus.PLAYING;
        while (gameStatus == GameStatus.PLAYING) {
            Player p = turn.pollFirst();
            int row = rand.nextInt(0, board.getSize());
            int col = rand.nextInt(0, board.getSize());
            boolean add = board.addPiece(row, col, p);
            System.out.println(row + " row " + col + " col");
            if (!add) {
                turn.offerFirst(p);
                System.out.println("Not Added ");
                if (!board.isFree()) {
                    gameStatus = GameStatus.DRAW;
                    board.printBoard();
                    System.out.println("draw");
                    break;
                }
            } else {
                turn.offerLast(p);
                boolean isWinner = false;
                for (IWinStrategy curStrategy : strategy) {
                    isWinner = isWinner || curStrategy.checkWinner(board, row, col, p);
                }
                if (isWinner) {
                    gameStatus = GameStatus.WIN;
                    board.printBoard();
                    System.out.println(p + " wins");
                }
            }
        }
        return gameStatus;
    }
}
