import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args){
        Game game=new Game(3);
        List<WinningStrategy> strategies=new ArrayList<>();
        strategies.add(new Diagonal());
//        strategies.add(new Horizontal());
        game.initializeGame(strategies);
        game.startGame();
    }
}