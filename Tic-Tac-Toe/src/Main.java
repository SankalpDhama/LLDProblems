import Strategy.HStrategy;
import Strategy.IWinStrategy;
import Strategy.VStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<IWinStrategy> strategyList = new ArrayList<>();
        strategyList.add(new HStrategy());
        strategyList.add(new VStrategy());
        Game game = new Game(3, strategyList);
        game.startGame();
    }
}